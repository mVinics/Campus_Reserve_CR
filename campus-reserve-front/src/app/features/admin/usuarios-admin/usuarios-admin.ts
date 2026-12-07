import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';

import {
  Usuario,
  UsuarioService
} from '../../../core/services/usuario.service';

@Component({
  selector: 'app-usuarios-admin',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './usuarios-admin.html',
  styleUrl: './usuarios-admin.css'
})
export class UsuariosAdmin implements OnInit {

  private readonly usuarioService =
    inject(UsuarioService);

  usuarios = signal<Usuario[]>([]);
  carregando = signal(false);
  erro = signal('');

  ngOnInit(): void {
    this.carregarUsuarios();
  }

  carregarUsuarios(): void {

    this.carregando.set(true);
    this.erro.set('');

    this.usuarioService.listarTodos().subscribe({

      next: usuarios => {
        this.usuarios.set(usuarios);
        this.carregando.set(false);
      },

      error: erro => {
        console.error(
          'Erro ao carregar usuários:',
          erro
        );

        this.erro.set(
          'Não foi possível carregar os usuários.'
        );

        this.carregando.set(false);
      }
    });
  }

  excluir(usuario: Usuario): void {

    const confirmar = window.confirm(
      `Deseja realmente excluir "${usuario.nome}"?`
    );

    if (!confirmar) {
      return;
    }

    this.usuarioService.excluir(usuario.id).subscribe({

      next: () => {

        this.usuarios.update(usuarios =>
          usuarios.filter(item =>
            item.id !== usuario.id
          )
        );
      },

      error: erro => {
        console.error(
          'Erro ao excluir usuário:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível excluir o usuário.'
        );
      }
    });
  }
}