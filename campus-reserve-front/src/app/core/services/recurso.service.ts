import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Recurso } from '../../models/recurso';

@Injectable({
  providedIn: 'root'
})
export class RecursoService {

  private readonly http = inject(HttpClient);

  private readonly apiUrl =
    'http://localhost:8080/api/recursos';

  listarTodos(): Observable<Recurso[]> {
    return this.http.get<Recurso[]>(
      this.apiUrl
    );
  }

  listarPorSala(salaId: number): Observable<Recurso[]> {
    return this.http.get<Recurso[]>(
      `${this.apiUrl}/sala/${salaId}`
    );
  }

  buscarPorId(id: number): Observable<Recurso> {
    return this.http.get<Recurso>(
      `${this.apiUrl}/${id}`
    );
  }

  cadastrar(recurso: {
    nome: string;
    descricao: string | null;
    quantidade: number;
    salaId: number;
  }): Observable<Recurso> {

    return this.http.post<Recurso>(
      this.apiUrl,
      recurso
    );
  }

  atualizar(
    id: number,
    recurso: {
      nome: string;
      descricao: string | null;
      quantidade: number;
      salaId: number;
    }
  ): Observable<Recurso> {

    return this.http.put<Recurso>(
      `${this.apiUrl}/${id}`,
      recurso
    );
  }

  excluir(id: number): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );
  }
}