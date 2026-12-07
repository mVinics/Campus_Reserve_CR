import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { SalaService } from '../../../core/services/sala.service';
import { Sala } from '../../../models/sala';

@Component({
  selector: 'app-lista-salas',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './lista-salas.html',
  styleUrl: './lista-salas.css'
})
export class ListaSalas implements OnInit {

  private readonly salaService = inject(SalaService);

  salas = signal<Sala[]>([]);
  carregando = signal(false);
  erro = signal('');

  ngOnInit(): void {
    this.carregarSalas();
  }

  carregarSalas(): void {

    this.carregando.set(true);
    this.erro.set('');

    this.salaService.listarTodas().subscribe({

      next: salas => {
        this.salas.set(salas);
        this.carregando.set(false);
      },

      error: erro => {
        console.error('Erro ao carregar salas:', erro);

        this.erro.set('Não foi possível carregar as salas.');
        this.carregando.set(false);
      }
    });
  }
}