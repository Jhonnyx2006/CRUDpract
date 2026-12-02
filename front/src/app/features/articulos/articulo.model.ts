export interface Articulo {
  id: number;
  seccionId: number;
  seccionNombre: string;
  nombre: string;
  descripcion: string;
  precio: number;
  sku: string;
  marca: string;
  modelo: string;
  activo: boolean;
}

export interface ArticuloRequest {
  seccionId: number;
  nombre: string;
  descripcion: string;
  precio: number;
  sku: string;
  marca: string;
  modelo: string;
  activo: boolean;
}