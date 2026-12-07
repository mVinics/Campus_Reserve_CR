import { inject } from '@angular/core';
import {
  HttpErrorResponse,
  HttpInterceptorFn
} from '@angular/common/http';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';

export const authInterceptor: HttpInterceptorFn = (req, next) => {

  const router = inject(Router);

  const rotaPublica =
    req.url.includes('/auth/login') ||
    (
      req.method === 'POST' &&
      req.url.includes('/api/usuarios')
    );

  if (rotaPublica) {
    return next(req);
  }

  const token = localStorage.getItem('token');

  const requestComToken = token
    ? req.clone({
        setHeaders: {
          Authorization: `Bearer ${token}`
        }
      })
    : req;

  return next(requestComToken).pipe(
    catchError((erro: HttpErrorResponse) => {

      if (erro.status === 401) {
        localStorage.removeItem('token');
        router.navigate(['/login']);
      }

      return throwError(() => erro);
    })
  );
};