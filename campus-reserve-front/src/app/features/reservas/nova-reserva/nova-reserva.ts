import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

import { Sala } from '../../../models/sala';

import { SalaService } from '../../../core/services/sala.service';
import { ReservaService } from '../../../core/services/reserva.service';

@Component({
  selector: 'app-nova-reserva',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './nova-reserva.html',
  styleUrl: './nova-reserva.css'
})
export class NovaReserva implements OnInit {

  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);

  private readonly salaService = inject(SalaService);
  private readonly reservaService = inject(ReservaService);

  sala = signal<Sala | null>(null);

  carregando = signal(false);
  salvando = signal(false);

  erro = signal('');
  sucesso = signal('');

  inicio = '';
  fim = '';

  quantidadeParticipantes = 1;

  justificativa = '';

  ngOnInit(): void {

    const salaId = Number(
      this.route.snapshot.paramMap.get('salaId')
    );

    this.carregarSala(salaId);
  }

  carregarSala(salaId: number): void {

    this.carregando.set(true);

    this.salaService.buscarPorId(salaId).subscribe({

      next: sala => {
        this.sala.set(sala);
        this.carregando.set(false);
      },

      error: erro => {
        console.error(
          'Erro ao carregar sala:',
          erro
        );

        this.erro.set(
          'Não foi possível carregar a sala.'
        );

        this.carregando.set(false);
      }
    });
  }

  cadastrar(): void {

    const salaAtual = this.sala();

    if (!salaAtual) {
      return;
    }

    this.erro.set('');
    this.sucesso.set('');
    this.salvando.set(true);

    this.reservaService.cadastrar({
      salaId: salaAtual.id,
      inicio: this.inicio,
      fim: this.fim,
      quantidadeParticipantes:
        this.quantidadeParticipantes,

      justificativa:
        this.justificativa.trim() || null
    }).subscribe({

      next: reserva => {

        this.sucesso.set(
          'Reserva criada com sucesso.'
        );

        this.salvando.set(false);

        this.router.navigate([
          '/reservas/minhas'
        ]);
      },

      error: erro => {

        console.error(
          'Erro ao criar reserva:',
          erro
        );

        this.tratarErro(erro);

        this.salvando.set(false);
      }
    });
  }

  private tratarErro(erro: any): void {

    if (erro.status === 409) {
      this.erro.set(
        'A sala já possui uma reserva nesse período.'
      );

      return;
    }

    if (erro.status === 422) {
      this.erro.set(
        erro.error?.detail ??
        'Os dados da reserva são inválidos.'
      );

      return;
    }

    if (erro.status === 400) {
      this.erro.set(
        'Verifique os dados informados.'
      );

      return;
    }

    this.erro.set(
      'Não foi possível realizar a reserva.'
    );
  }

  voltar(): void {
    this.router.navigate(['/salas']);
  }
}