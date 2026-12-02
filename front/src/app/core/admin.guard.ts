import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth.service';

export const adminGuard: CanActivateFn = () => {
  const auth = inject(AuthService);
  const router = inject(Router);
  const user = auth.currentUser();

  if (!auth.isAuthenticated()) return router.createUrlTree(['/login']);
  return user?.rol === 'ADMIN'
    ? true
    : router.createUrlTree(['/articulos']);
};
