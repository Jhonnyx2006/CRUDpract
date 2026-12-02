import { Routes } from '@angular/router';
import { ArticulosComponent } from './features/articulos/articulos.component';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'articulos',
    pathMatch: 'full'
  },
  {
    path: 'articulos',
    component: ArticulosComponent
  }
];