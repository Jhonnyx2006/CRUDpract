import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ArticuloService } from './articulo.service';
import { Articulo, ArticuloRequest } from './articulo.model';

@Component({
  selector: 'app-articulos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './articulos.component.html'
})
export class ArticulosComponent implements OnInit {
  private svc = inject(ArticuloService);
  private fb = inject(FormBuilder);

  articulos = signal<Articulo[]>([]);
  page = signal(0);
  totalPages = signal(0);
  totalElements = signal(0);

  modalOpen = signal(false);
  editingId = signal<number | null>(null);
  error = signal<string | null>(null);
  loading = signal(false);

  form = this.fb.group({
    seccionId:  [1, [Validators.required, Validators.min(1)]],
    nombre:     ['', [Validators.required, Validators.maxLength(150)]],
    descripcion:[''],
    precio:     [0, [Validators.required, Validators.min(0)]],
    sku:        [''],
    marca:      [''],
    modelo:     [''],
    activo:     [true]
  });

  ngOnInit() { this.load(); }

  load() {
    this.loading.set(true);
    this.svc.page(this.page(), 10).subscribe({
      next: p => {
        this.articulos.set(p.content);
        this.totalPages.set(p.totalPages);
        this.totalElements.set(p.totalElements);
        this.loading.set(false);
      },
      error: e => { this.error.set(e.error?.message ?? 'Error al cargar'); this.loading.set(false); }
    });
  }

  openCreate() {
    this.editingId.set(null);
    this.form.reset({ seccionId: 1, activo: true, precio: 0 });
    this.modalOpen.set(true);
  }

  openEdit(a: Articulo) {
    this.editingId.set(a.id);
    this.form.patchValue(a);
    this.modalOpen.set(true);
  }

 save() {
  if (this.form.invalid) {
    this.form.markAllAsTouched();
    return;
  }

  const body = this.form.value as ArticuloRequest;
  const id = this.editingId();

  const op$ = id == null
    ? this.svc.createArticulo(body)
    : this.svc.updateArticulo(id, body);

  op$.subscribe({
    next: () => {
      this.modalOpen.set(false);
      this.load();
    },
    error: (e) => {
      this.error.set(
        e.error?.message ?? 'Error al guardar'
      );
    }
  });
}

  remove(a: Articulo) {
    if (!confirm(`¿Eliminar "${a.nombre}"?`)) return;
    this.svc.remove(a.id).subscribe({
      next: () => this.load(),
      error: e => this.error.set(e.error?.message ?? 'Error al borrar')
    });
  }

  close() { this.modalOpen.set(false); }

  nextPage() { if (this.page() < this.totalPages() - 1) { this.page.update(p => p + 1); this.load(); } }
  prevPage() { if (this.page() > 0) { this.page.update(p => p - 1); this.load(); } }
}