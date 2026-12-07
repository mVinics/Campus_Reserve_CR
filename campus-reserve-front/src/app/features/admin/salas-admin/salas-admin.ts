import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { Sala } from '../../../models/sala';
import { SalaService } from '../../../core/services/sala.service';

@Component({
  selector: 'app-salas-admin',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './salas-admin.html',
  styleUrl: './salas-admin.css'
})
export class SalasAdmin implements OnInit {

  private readonly salaService = inject(SalaService);

  salas = signal<Sala[]>([]);
  carregando = signal(false);
  erro = signal('');

  nome = '';
  descricao = '';
  capacidade = 1;

  tipo: Sala['tipo'] = 'SALA';
  status: Sala['status'] = 'DISPONIVEL';

  editandoId = signal<number | null>(null);

  nomeEdicao = '';
  descricaoEdicao = '';
  capacidadeEdicao = 1;
  tipoEdicao: Sala['tipo'] = 'SALA';
  statusEdicao: Sala['status'] = 'DISPONIVEL';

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
        console.error(
          'Erro ao carregar salas:',
          erro
        );

        this.erro.set(
          'Não foi possível carregar as salas.'
        );

        this.carregando.set(false);
      }
    });
  }

  cadastrar(): void {
    this.erro.set('');

    this.salaService.cadastrar({
      nome: this.nome,
      descricao: this.descricao || null,
      capacidade: this.capacidade,
      tipo: this.tipo,
      status: this.status
    }).subscribe({
      next: sala => {

        this.salas.update(salas => [
          ...salas,
          sala
        ]);

        this.limparFormulario();
      },

      error: erro => {
        console.error(
          'Erro ao cadastrar sala:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível cadastrar a sala.'
        );
      }
    });
  }

  iniciarEdicao(sala: Sala): void {
    this.editandoId.set(sala.id);

    this.nomeEdicao = sala.nome;
    this.descricaoEdicao = sala.descricao ?? '';
    this.capacidadeEdicao = sala.capacidade;
    this.tipoEdicao = sala.tipo;
    this.statusEdicao = sala.status;
  }

  cancelarEdicao(): void {
    this.editandoId.set(null);
  }

  salvarEdicao(id: number): void {

    this.erro.set('');

    this.salaService.atualizar(id, {
      nome: this.nomeEdicao,
      descricao: this.descricaoEdicao || null,
      capacidade: this.capacidadeEdicao,
      tipo: this.tipoEdicao,
      status: this.statusEdicao
    }).subscribe({

      next: salaAtualizada => {

        this.salas.update(salas =>
          salas.map(sala =>
            sala.id === salaAtualizada.id
              ? salaAtualizada
              : sala
          )
        );

        this.editandoId.set(null);
      },

      error: erro => {
        console.error(
          'Erro ao atualizar sala:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível atualizar a sala.'
        );
      }
    });
  }

  excluir(sala: Sala): void {
    const confirmar = window.confirm(
      `Deseja realmente excluir a sala "${sala.nome}"?`
    );

    if (!confirmar) {
      return;
    }

    this.erro.set('');

    this.salaService.excluir(sala.id).subscribe({

      next: () => {

        this.salas.update(salas =>
          salas.filter(item =>
            item.id !== sala.id
          )
        );
      },

      error: erro => {
        console.error(
          'Erro ao excluir sala:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível excluir a sala.'
        );
      }
    });
  }

  private limparFormulario(): void {
    this.nome = '';
    this.descricao = '';
    this.capacidade = 1;
    this.tipo = 'SALA';
    this.status = 'DISPONIVEL';
  }
}