import { CommonModule } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Usuario, UsuarioRequest } from './usuario.model';
import { UsuarioService } from './usuario.service';

@Component({
  selector: 'app-usuarios',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './usuarios.component.html'
})
export class UsuariosComponent implements OnInit {
  private readonly usuarioService = inject(UsuarioService);
  private readonly formBuilder = inject(FormBuilder);

  readonly usuarios = signal<Usuario[]>([]);
  readonly loading = signal(false);
  readonly saving = signal(false);
  readonly modalOpen = signal(false);
  readonly editingId = signal<number | null>(null);
  readonly error = signal<string | null>(null);

  readonly form = this.formBuilder.nonNullable.group({
    nombre: ['', [Validators.required, Validators.maxLength(100)]],
    apellido: ['', [Validators.required, Validators.maxLength(100)]],
    email: ['', [Validators.required, Validators.email, Validators.maxLength(150)]],
    password: ['', [Validators.maxLength(100)]],
    rol: ['VENDEDOR' as 'ADMIN' | 'VENDEDOR', Validators.required]
  });

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading.set(true);
    this.error.set(null);
    this.usuarioService.list().subscribe({
      next: usuarios => {
        this.usuarios.set(usuarios);
        this.loading.set(false);
      },
      error: error => {
        this.error.set(this.errorMessage(error, 'No se pudieron cargar los usuarios.'));
        this.loading.set(false);
      }
    });
  }

  openCreate(): void {
    this.editingId.set(null);
    this.form.reset({ nombre: '', apellido: '', email: '', password: '', rol: 'VENDEDOR' });
    this.form.controls.password.addValidators(Validators.required);
    this.form.controls.password.updateValueAndValidity();
    this.modalOpen.set(true);
  }

  openEdit(usuario: Usuario): void {
    this.editingId.set(usuario.idUsuario);
    this.form.reset({
      nombre: usuario.nombre,
      apellido: usuario.apellido,
      email: usuario.email,
      password: '',
      rol: usuario.rol
    });
    this.form.controls.password.removeValidators(Validators.required);
    this.form.controls.password.updateValueAndValidity();
    this.modalOpen.set(true);
  }

  save(): void {
    if (this.form.invalid || this.saving()) {
      this.form.markAllAsTouched();
      return;
    }

    const request: UsuarioRequest = this.form.getRawValue();
    const id = this.editingId();
    this.saving.set(true);
    this.error.set(null);

    const operation = id === null
      ? this.usuarioService.create(request)
      : this.usuarioService.update(id, request);

    operation.subscribe({
      next: () => {
        this.saving.set(false);
        this.modalOpen.set(false);
        this.load();
      },
      error: error => {
        this.error.set(this.errorMessage(error, 'No se pudo guardar el usuario.'));
        this.saving.set(false);
      }
    });
  }

  close(): void {
    this.modalOpen.set(false);
  }

  private errorMessage(error: unknown, fallback: string): string {
    if (!(error instanceof HttpErrorResponse)) return fallback;
    if (error.status === 409) return 'Ya existe un usuario con ese correo.';
    if (error.status === 403) return 'Solo un administrador puede gestionar usuarios.';
    return error.error?.message ?? fallback;
  }
}
