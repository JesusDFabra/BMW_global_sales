import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { BmwGlobalSales } from '../models/bmw-global-sales.model';
import { Region } from '../models/region.model';
import { Modelo } from '../models/modelo.model';
import { PageResponse } from '../models/page.model';

const API_URL = 'http://localhost:8080/api';

export interface SalesFilters {
  year?: number;
  month?: number;
  regionId?: number;
  modeloId?: number;
  page?: number;
  size?: number;
}

@Injectable({ providedIn: 'root' })
export class BmwSalesService {

  constructor(private http: HttpClient) {}

  getSales(filters: SalesFilters = {}): Observable<PageResponse<BmwGlobalSales>> {
    let params = new HttpParams();
    if (filters.year != null) params = params.set('year', filters.year);
    if (filters.month != null) params = params.set('month', filters.month);
    if (filters.regionId != null) params = params.set('regionId', filters.regionId);
    if (filters.modeloId != null) params = params.set('modeloId', filters.modeloId);
    params = params.set('page', (filters.page ?? 0).toString());
    params = params.set('size', (filters.size ?? 20).toString());

    return this.http.get<PageResponse<BmwGlobalSales>>(`${API_URL}/sales`, { params });
  }

  getRegions(): Observable<Region[]> {
    return this.http.get<Region[]>(`${API_URL}/regions`);
  }

  getModelos(): Observable<Modelo[]> {
    return this.http.get<Modelo[]>(`${API_URL}/modelos`);
  }

  getYears(): Observable<number[]> {
    return this.http.get<number[]>(`${API_URL}/years`);
  }
}
