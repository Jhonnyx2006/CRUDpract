import { Routes } from '@angular/router';
import { ArticulosComponent } from './features/articulos/articulos.component';
import { LoginComponent } from './features/login/login.component';
import { authGuard } from './core/auth.guard';
import { UsuariosComponent } from './features/usuarios/usuarios.component';
import { adminGuard } from './core/admin.guard';

export const routes: Routes = [
  {
    path: '',
    pathMatch: 'full',
    redirectTo: 'articulos'
  },
  {
    path: 'login',
    component: LoginComponent
  },
  {
    path: 'articulos',
    component: ArticulosComponent,
    canActivate: [authGuard]
  },
  {
    path: 'usuarios',
    component: UsuariosComponent,
    canActivate: [adminGuard]
  }
];