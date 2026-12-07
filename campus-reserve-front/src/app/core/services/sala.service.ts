import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Sala } from '../../models/sala';

@Injectable({
  providedIn: 'root'
})
export class SalaService {

  private readonly http = inject(HttpClient);

  private readonly apiUrl =
    'http://localhost:8080/api/salas';

  listarTodas(): Observable<Sala[]> {
    return this.http.get<Sala[]>(
      this.apiUrl
    );
  }

  buscarPorId(id: number): Observable<Sala> {
    return this.http.get<Sala>(
      `${this.apiUrl}/${id}`
    );
  }

  cadastrar(
    sala: Omit<Sala, 'id'>
  ): Observable<Sala> {

    return this.http.post<Sala>(
      this.apiUrl,
      sala
    );
  }

  atualizar(
    id: number,
    sala: Omit<Sala, 'id'>
  ): Observable<Sala> {

    return this.http.put<Sala>(
      `${this.apiUrl}/${id}`,
      sala
    );
  }

  excluir(id: number): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );
  }
}