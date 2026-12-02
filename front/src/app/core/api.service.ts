import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';

export interface PageResponse<T> {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
  first: boolean;
  last: boolean;
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  protected http = inject(HttpClient);
  protected baseUrl = environment.apiUrl;

  list<T>(path: string, page = 0, size = 10, sort = 'id,asc'): Observable<PageResponse<T>> {
    const params = new HttpParams()
      .set('page', page).set('size', size).set('sort', sort);
    return this.http.get<PageResponse<T>>(`${this.baseUrl}/${path}`, { params });
  }

  get<T>(path: string, id: string | number): Observable<T> {
    return this.http.get<T>(`${this.baseUrl}/${path}/${id}`);
  }

  create<T>(path: string, body: unknown): Observable<T> {
    return this.http.post<T>(`${this.baseUrl}/${path}`, body);
  }

  update<T>(path: string, id: string | number, body: unknown): Observable<T> {
    return this.http.put<T>(`${this.baseUrl}/${path}/${id}`, body);
  }

  delete(path: string, id: string | number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${path}/${id}`);
  }
}