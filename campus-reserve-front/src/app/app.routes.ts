import { Routes } from '@angular/router';

import { Login } from './features/auth/login/login';
import { ListaSalas } from './features/salas/lista-salas/lista-salas';
import { DetalheSala } from './features/salas/detalhe-sala/detalhe-sala';
import { NovaReserva } from './features/reservas/nova-reserva/nova-reserva';
import { MinhasReservas } from './features/reservas/minhas-reservas/minhas-reservas';
import { authGuard } from './core/guards/auth.guard';
import { adminGuard } from './core/guards/admin.guard';
import { ReservasAdmin } from './features/admin/reservas-admin/reservas-admin';
import { SalasAdmin } from './features/admin/salas-admin/salas-admin';
import { RecursosAdmin } from './features/admin/recursos-admin/recursos-admin';
import { UsuariosAdmin } from './features/admin/usuarios-admin/usuarios-admin';
import { Cadastro } from './features/auth/cadastro/cadastro';

export const routes: Routes = [
  {
    path: 'login',
    component: Login
  },

  {
    path: 'salas',
    component: ListaSalas,
    canActivate: [authGuard]
  },

  {
    path: 'salas/:id',
    component: DetalheSala,
    canActivate: [authGuard]
  },

  {
    path: 'reservas/nova/:salaId',
    component: NovaReserva,
    canActivate: [authGuard]
  },

  {
    path: 'reservas/minhas',
    component: MinhasReservas,
    canActivate: [authGuard]
  },
  
  {
    path: 'admin',
    redirectTo: 'admin/reservas',
    pathMatch: 'full'
  },

  {
    path: 'admin/reservas',
    component: ReservasAdmin,
    canActivate: [adminGuard]
  },

  {
    path: 'admin/salas',
    component: SalasAdmin,
    canActivate: [adminGuard]
  },

  {
    path: 'admin/recursos',
    component: RecursosAdmin,
    canActivate: [adminGuard]
  },

  {
    path: 'admin/usuarios',
    component: UsuariosAdmin,
    canActivate: [adminGuard]
  },

  {
    path: 'cadastro',
    component: Cadastro
  },

  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },

  {
    path: '**',
    redirectTo: 'login'
  }
];