export interface BmwGlobalSales {
  id: number;
  year: number;
  month: number;
  regionId: number;
  regionNombre: string;
  modeloId: number;
  modeloNombre: string;
  unitsSold: number;
  avgPrice: number;
  revenue: number;
  gdpGrowth: number | null;
}
