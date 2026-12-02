import { HttpClient } from '@angular/common/http';
import { Injectable, inject, signal } from '@angular/core';
import { Observable, tap } from 'rxjs';
import { environment } from '../environments/environment';

export type UserRole = 'ADMIN' | 'VENDEDOR';

export interface AuthUser {
  idUsuario: number;
  nombre: string;
  apellido: string;
  email: string;
  rol: UserRole;
}

export interface LoginResponse {
  token: string;
  usuario: AuthUser;
}

export interface LoginRequest {
  email: string;
  password: string;
}

const TOKEN_KEY = 'erp.accessToken';
const USER_KEY = 'erp.authUser';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly accessToken = signal(sessionStorage.getItem(TOKEN_KEY));
  readonly currentUser = signal<AuthUser | null>(this.readUser());

  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http
      .post<LoginResponse>(`${environment.apiUrl}/auth/login`, credentials)
      .pipe(tap(response => this.saveSession(response)));
  }

  token(): string | null {
    return this.accessToken();
  }

  isAuthenticated(): boolean {
    return this.accessToken() !== null && this.currentUser() !== null;
  }

  logout(): void {
    sessionStorage.removeItem(TOKEN_KEY);
    sessionStorage.removeItem(USER_KEY);
    this.accessToken.set(null);
    this.currentUser.set(null);
  }

  private saveSession(response: LoginResponse): void {
    sessionStorage.setItem(TOKEN_KEY, response.token);
    sessionStorage.setItem(USER_KEY, JSON.stringify(response.usuario));
    this.accessToken.set(response.token);
    this.currentUser.set(response.usuario);
  }

  private readUser(): AuthUser | null {
    const storedUser = sessionStorage.getItem(USER_KEY);
    if (!storedUser) return null;

    try {
      const user: unknown = JSON.parse(storedUser);
      if (isAuthUser(user)) return user;
    } catch (error) {
      if (!(error instanceof SyntaxError)) throw error;
    }

    sessionStorage.removeItem(TOKEN_KEY);
    sessionStorage.removeItem(USER_KEY);
    return null;
  }
}

function isAuthUser(value: unknown): value is AuthUser {
  if (typeof value !== 'object' || value === null) return false;
  const user = value as Record<string, unknown>;
  return (
    typeof user['idUsuario'] === 'number' &&
    typeof user['nombre'] === 'string' &&
    typeof user['apellido'] === 'string' &&
    typeof user['email'] === 'string' &&
    (user['rol'] === 'ADMIN' || user['rol'] === 'VENDEDOR')
  );
}
