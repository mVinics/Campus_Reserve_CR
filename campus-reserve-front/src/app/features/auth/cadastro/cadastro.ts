import {
  Component,
  inject,
  signal
} from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { UsuarioService } from '../../../core/services/usuario.service';

@Component({
  selector: 'app-cadastro',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink
  ],
  templateUrl: './cadastro.html',
  styleUrl: './cadastro.css'
})
export class Cadastro {

  private readonly usuarioService = inject(UsuarioService);
  private readonly router = inject(Router);

  nome = '';
  email = '';
  senha = '';

  salvando = signal(false);
  erro = signal('');

  cadastrar(): void {

    this.erro.set('');
    this.salvando.set(true);

    this.usuarioService.cadastrar({
      nome: this.nome,
      email: this.email,
      senha: this.senha
    }).subscribe({

      next: () => {
        this.salvando.set(false);

        this.router.navigate(['/login']);
      },

      error: erro => {
        console.error(
          'Erro ao cadastrar usuário:',
          erro
        );

        this.erro.set(
          erro.error?.detail ??
          'Não foi possível realizar o cadastro.'
        );

        this.salvando.set(false);
      }
    });
  }
}