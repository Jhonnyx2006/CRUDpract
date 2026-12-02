import { UserRole } from '../../core/auth.service';

export interface Usuario {
  idUsuario: number;
  nombre: string;
  apellido: string;
  email: string;
  rol: UserRole;
}

export interface UsuarioRequest {
  nombre: string;
  apellido: string;
  email: string;
  password: string;
  rol: UserRole;
}
