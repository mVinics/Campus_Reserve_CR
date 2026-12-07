import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { Recurso } from '../../../models/recurso';
import { Sala } from '../../../models/sala';

import { RecursoService } from '../../../core/services/recurso.service';
import { SalaService } from '../../../core/services/sala.service';

@Component({
  selector: 'app-recursos-admin',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './recursos-admin.html',
  styleUrl: './recursos-admin.css'
})
export class RecursosAdmin implements OnInit {

  private readonly recursoService = inject(RecursoService);
  private readonly salaService = inject(SalaService);

  recursos = signal<Recurso[]>([]);
  salas = signal<Sala[]>([]);

  carregando = signal(false);
  erro = signal('');

  editandoId = signal<number | null>(null);

  nome = '';
  descricao = '';
  quantidade = 1;
  salaId: number | null = null;

  nomeEdicao = '';
  descricaoEdicao = '';
  quantidadeEdicao = 1;
  salaIdEdicao: number | null = null;

  ngOnInit(): void {
    this.carregarSalas();
    this.carregarRecursos();
  }

  carregarSalas(): void {

    this.salaService.listarTodas().subscribe({
      next: salas => {
        this.salas.set(salas);
      },

      error: erro => {
        console.error('Erro ao carregar salas:', erro);
      }
    });
  }

  carregarRecursos(): void {

    this.carregando.set(true);
    this.erro.set('');

    this.recursoService.listarTodos().subscribe({
      next: recursos => {
        this.recursos.set(recursos);
        this.carregando.set(false);
      },

      error: erro => {
        console.error(
          'Erro ao carregar recursos:',
          erro
        );

        this.erro.set(
          'Não foi possível carregar os recursos.'
        );

        this.carregando.set(false);
      }
    });
  }

  cadastrar(): void {

    if (this.salaId === null) {
      this.erro.set('Selecione uma sala.');
      return;
    }

    this.erro.set('');

    this.recursoService.cadastrar({
      nome: this.nome,
      descricao: this.descricao || null,
      quantidade: this.quantidade,
      salaId: this.salaId
    }).subscribe({

      next: recurso => {

        this.recursos.update(recursos => [
          ...recursos,
          recurso
        ]);

        this.limparFormulario();
      },

      error: erro => {
        console.error(
          'Erro ao cadastrar recurso:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível cadastrar o recurso.'
        );
      }
    });
  }

  iniciarEdicao(recurso: Recurso): void {

    this.editandoId.set(recurso.id);

    this.nomeEdicao = recurso.nome;
    this.descricaoEdicao = recurso.descricao ?? '';
    this.quantidadeEdicao = recurso.quantidade;
    this.salaIdEdicao = recurso.salaId;
  }

  cancelarEdicao(): void {
    this.editandoId.set(null);
  }

  salvarEdicao(id: number): void {

    if (this.salaIdEdicao === null) {
      this.erro.set('Selecione uma sala.');
      return;
    }

    this.recursoService.atualizar(id, {
      nome: this.nomeEdicao,
      descricao: this.descricaoEdicao || null,
      quantidade: this.quantidadeEdicao,
      salaId: this.salaIdEdicao
    }).subscribe({

      next: recursoAtualizado => {

        this.recursos.update(recursos =>
          recursos.map(recurso =>
            recurso.id === recursoAtualizado.id
              ? recursoAtualizado
              : recurso
          )
        );

        this.editandoId.set(null);
      },

      error: erro => {
        console.error(
          'Erro ao atualizar recurso:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível atualizar o recurso.'
        );
      }
    });
  }

  excluir(recurso: Recurso): void {

    const confirmar = window.confirm(
      `Deseja realmente excluir o recurso "${recurso.nome}"?`
    );

    if (!confirmar) {
      return;
    }

    this.recursoService.excluir(recurso.id).subscribe({

      next: () => {

        this.recursos.update(recursos =>
          recursos.filter(item =>
            item.id !== recurso.id
          )
        );
      },

      error: erro => {
        console.error(
          'Erro ao excluir recurso:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível excluir o recurso.'
        );
      }
    });
  }

  private limparFormulario(): void {

    this.nome = '';
    this.descricao = '';
    this.quantidade = 1;
    this.salaId = null;
  }
}