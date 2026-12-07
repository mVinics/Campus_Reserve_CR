import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

import { LoginRequest } from '../../models/login-request';
import { LoginResponse } from '../../models/login-response';

interface JwtPayload {
  sub: string;
  perfil: 'ADMIN' | 'PROFESSOR' | 'ALUNO';
  usuarioId: number;
  exp: number;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private readonly http = inject(HttpClient);

  private readonly apiUrl = 'http://localhost:8080';

  login(request: LoginRequest): Observable<LoginResponse> {
    return this.http
      .post<LoginResponse>(
        `${this.apiUrl}/auth/login`,
        request
      )
      .pipe(
        tap(response => {
          localStorage.setItem(
            'token',
            response.token
          );
        })
      );
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  private decodificarToken(): JwtPayload | null {
    const token = this.getToken();

    if (!token) {
      return null;
    }

    try {
      const payload = token.split('.')[1];

      const json = atob(
        payload
          .replace(/-/g, '+')
          .replace(/_/g, '/')
      );

      return JSON.parse(json);
    } catch {
      return null;
    }
  }

  getEmail(): string | null {
    return this.decodificarToken()?.sub ?? null;
  }

  getPerfil(): 'ADMIN' | 'PROFESSOR' | 'ALUNO' | null {
    return this.decodificarToken()?.perfil ?? null;
  }

  getUsuarioId(): number | null {
    return this.decodificarToken()?.usuarioId ?? null;
  }

  isAdmin(): boolean {
    return this.getPerfil() === 'ADMIN';
  }

  tokenExpirado(): boolean {
    const payload = this.decodificarToken();

    if (!payload) {
      return true;
    }

    const agora = Math.floor(Date.now() / 1000);

    return payload.exp <= agora;
  }

  estaAutenticado(): boolean {
    return this.getToken() !== null
      && !this.tokenExpirado();
  }

  logout(): void {
    localStorage.removeItem('token');
  }
}