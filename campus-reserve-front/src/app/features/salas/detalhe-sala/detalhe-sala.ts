import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';

import { Sala } from '../../../models/sala';
import { Recurso } from '../../../models/recurso';
import { SalaService } from '../../../core/services/sala.service';
import { RecursoService } from '../../../core/services/recurso.service';

@Component({
  selector: 'app-detalhe-sala',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './detalhe-sala.html',
  styleUrl: './detalhe-sala.css'
})
export class DetalheSala implements OnInit {

  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  private readonly salaService = inject(SalaService);
  private readonly recursoService = inject(RecursoService);

  sala = signal<Sala | null>(null);
  recursos = signal<Recurso[]>([]);

  carregando = signal(false);
  erro = signal('');

  ngOnInit(): void {
    const id = Number(
      this.route.snapshot.paramMap.get('id')
    );

    this.carregarSala(id);
  }

  carregarSala(id: number): void {

    this.carregando.set(true);
    this.erro.set('');

    this.salaService.buscarPorId(id).subscribe({
      next: sala => {
        this.sala.set(sala);
        this.carregarRecursos(id);
      },

      error: erro => {
        console.error('Erro ao carregar sala:', erro);

        this.erro.set('Não foi possível carregar a sala.');
        this.carregando.set(false);
      }
    });
  }

  carregarRecursos(salaId: number): void {

    this.recursoService.listarPorSala(salaId).subscribe({
      next: recursos => {
        this.recursos.set(recursos);
        this.carregando.set(false);
      },

      error: erro => {
        console.error('Erro ao carregar recursos:', erro);

        this.erro.set('Não foi possível carregar os recursos da sala.');
        this.carregando.set(false);
      }
    });
  }

  reservar(): void {

    const salaAtual = this.sala();

    if (!salaAtual) {
      return;
    }

    this.router.navigate([
      '/reservas/nova',
      salaAtual.id
    ]);
  }

  voltar(): void {
    this.router.navigate(['/salas']);
  }
}