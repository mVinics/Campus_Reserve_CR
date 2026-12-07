import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { CriarReservaRequest } from '../../models/criar-reserva-request';
import { Reserva } from '../../models/reserva';

@Injectable({
  providedIn: 'root'
})
export class ReservaService {

  private readonly http = inject(HttpClient);

  private readonly apiUrl =
    'http://localhost:8080/api/reservas';

  cadastrar(
    request: CriarReservaRequest
  ): Observable<Reserva> {

    return this.http.post<Reserva>(
      this.apiUrl,
      request
    );
  }

  listarMinhas(): Observable<Reserva[]> {
    return this.http.get<Reserva[]>(
      `${this.apiUrl}/minhas`
    );
  }

  cancelar(id: number): Observable<Reserva> {
    return this.http.patch<Reserva>(
      `${this.apiUrl}/${id}/cancelar`,
      {}
    );
  }

  listarTodas(): Observable<Reserva[]> {
    return this.http.get<Reserva[]>(
      this.apiUrl
    );
  }

  aprovar(id: number): Observable<Reserva> {
    return this.http.patch<Reserva>(
      `${this.apiUrl}/${id}/aprovar`,
      {}
    );
  }

  rejeitar(id: number): Observable<Reserva> {
    return this.http.patch<Reserva>(
      `${this.apiUrl}/${id}/rejeitar`,
      {}
    );
  }
}