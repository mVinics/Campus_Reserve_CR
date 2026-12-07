import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

import { Reserva } from '../../../models/reserva';
import { ReservaService } from '../../../core/services/reserva.service';

@Component({
  selector: 'app-minhas-reservas',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './minhas-reservas.html',
  styleUrl: './minhas-reservas.css'
})
export class MinhasReservas implements OnInit {

  private readonly reservaService = inject(ReservaService);
  private readonly router = inject(Router);

  reservas = signal<Reserva[]>([]);
  carregando = signal(false);
  erro = signal('');

  ngOnInit(): void {
    this.carregarReservas();
  }

  carregarReservas(): void {
    this.carregando.set(true);
    this.erro.set('');

    this.reservaService.listarMinhas().subscribe({
      next: reservas => {
        this.reservas.set(reservas);
        this.carregando.set(false);
      },

      error: erro => {
        console.error('Erro ao carregar reservas:', erro);

        this.erro.set(
          'Não foi possível carregar suas reservas.'
        );

        this.carregando.set(false);
      }
    });
  }

  voltar(): void {
    this.router.navigate(['/salas']);
  }

  cancelar(reserva: Reserva): void {
    this.erro.set('');

    this.reservaService.cancelar(reserva.id).subscribe({

      next: reservaAtualizada => {

        this.reservas.update(reservas =>
          reservas.map(item =>
            item.id === reservaAtualizada.id
              ? reservaAtualizada
              : item
          )
        );
      },

      error: erro => {
        console.error(
          'Erro ao cancelar reserva:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível cancelar a reserva.'
        );
      }
    });
  }
}