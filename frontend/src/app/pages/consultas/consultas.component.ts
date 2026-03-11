import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BmwSalesService, SalesFilters } from '../../services/bmw-sales.service';
import { BmwGlobalSales } from '../../models/bmw-global-sales.model';
import { Region } from '../../models/region.model';
import { Modelo } from '../../models/modelo.model';

@Component({
  selector: 'app-consultas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './consultas.component.html',
  styleUrl: './consultas.component.scss'
})
export class ConsultasComponent implements OnInit {
  sales: BmwGlobalSales[] = [];
  regions: Region[] = [];
  modelos: Modelo[] = [];
  years: number[] = [];

  filters: SalesFilters = { page: 0, size: 20 };
  totalElements = 0;
  totalPages = 0;
  currentPage = 0;
  loading = false;
  error: string | null = null;

  readonly months = [
    { value: 1, label: 'Enero' }, { value: 2, label: 'Febrero' }, { value: 3, label: 'Marzo' },
    { value: 4, label: 'Abril' }, { value: 5, label: 'Mayo' }, { value: 6, label: 'Junio' },
    { value: 7, label: 'Julio' }, { value: 8, label: 'Agosto' }, { value: 9, label: 'Septiembre' },
    { value: 10, label: 'Octubre' }, { value: 11, label: 'Noviembre' }, { value: 12, label: 'Diciembre' }
  ];

  constructor(private bmwSales: BmwSalesService) {}

  ngOnInit(): void {
    this.loadCatalogues();
    this.search();
  }

  loadCatalogues(): void {
    this.bmwSales.getRegions().subscribe({ next: (r) => this.regions = r, error: () => {} });
    this.bmwSales.getModelos().subscribe({ next: (m) => this.modelos = m, error: () => {} });
    this.bmwSales.getYears().subscribe({ next: (y) => this.years = y, error: () => {} });
  }

  search(): void {
    this.loading = true;
    this.error = null;
    this.bmwSales.getSales(this.filters).subscribe({
      next: (page) => {
        this.sales = page.content;
        this.totalElements = page.totalElements;
        this.totalPages = page.totalPages;
        this.currentPage = page.number;
        this.loading = false;
      },
      error: (err) => {
        this.error = err?.message || 'Error al cargar las ventas. ¿Está el backend en marcha en http://localhost:8080?';
        this.loading = false;
      }
    });
  }

  onFilterChange(): void {
    this.filters.page = 0;
    this.search();
  }

  goToPage(p: number): void {
    if (p < 0 || p >= this.totalPages) return;
    this.filters.page = p;
    this.search();
  }

  formatCurrency(value: number | undefined): string {
    if (value == null) return '—';
    return new Intl.NumberFormat('es-ES', { style: 'currency', currency: 'EUR' }).format(value);
  }

  formatNumber(value: number | undefined): string {
    if (value == null) return '—';
    return new Intl.NumberFormat('es-ES').format(value);
  }
}
