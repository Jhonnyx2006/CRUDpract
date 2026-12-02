import { Injectable } from '@angular/core';
import { ApiService } from '../../core/api.service';
import { Articulo, ArticuloRequest } from './articulo.model';

@Injectable({ providedIn: 'root' })
export class ArticuloService extends ApiService {
  private path = 'articulos';

  page(page = 0, size = 10) { return this.list<Articulo>(this.path, page, size); }
  byId(id: number)          { return this.get<Articulo>(this.path, id); }
  createArticulo(body: ArticuloRequest) { return super.create<Articulo>(this.path, body); }
  updateArticulo(id: number, body: ArticuloRequest) { return super.update<Articulo>(this.path, id, body); }
  remove(id: number)        { return this.delete(this.path, id); }
}