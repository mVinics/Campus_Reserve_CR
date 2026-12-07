import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';

import { Reserva } from '../../../models/reserva';
import { ReservaService } from '../../../core/services/reserva.service';

@Component({
  selector: 'app-reservas-admin',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reservas-admin.html',
  styleUrl: './reservas-admin.css'
})
export class ReservasAdmin implements OnInit {

  private readonly reservaService = inject(ReservaService);

  reservas = signal<Reserva[]>([]);

  carregando = signal(false);
  erro = signal('');

  ngOnInit(): void {
    this.carregarReservas();
  }

  carregarReservas(): void {

    this.carregando.set(true);
    this.erro.set('');

    this.reservaService.listarTodas().subscribe({

      next: reservas => {
        this.reservas.set(reservas);
        this.carregando.set(false);
      },

      error: erro => {
        console.error(
          'Erro ao carregar reservas:',
          erro
        );

        this.erro.set(
          'Não foi possível carregar as reservas.'
        );

        this.carregando.set(false);
      }
    });
  }

  aprovar(reserva: Reserva): void {

    this.erro.set('');

    this.reservaService.aprovar(reserva.id).subscribe({

      next: reservaAtualizada => {

        this.atualizarReserva(
          reservaAtualizada
        );
      },

      error: erro => {
        console.error(
          'Erro ao aprovar reserva:',
          erro
        );

        this.tratarErro(
          erro,
          'Não foi possível aprovar a reserva.'
        );
      }
    });
  }

  rejeitar(reserva: Reserva): void {

    this.erro.set('');

    this.reservaService.rejeitar(reserva.id).subscribe({

      next: reservaAtualizada => {

        this.atualizarReserva(
          reservaAtualizada
        );
      },

      error: erro => {
        console.error(
          'Erro ao rejeitar reserva:',
          erro
        );

        this.tratarErro(
          erro,
          'Não foi possível rejeitar a reserva.'
        );
      }
    });
  }

  private atualizarReserva(
    reservaAtualizada: Reserva
  ): void {

    this.reservas.update(reservas =>
      reservas.map(reserva =>
        reserva.id === reservaAtualizada.id
          ? reservaAtualizada
          : reserva
      )
    );
  }

  private tratarErro(
    erro: any,
    mensagemPadrao: string
  ): void {

    this.erro.set(
      erro.error?.detail ??
      mensagemPadrao
    );
  }
}