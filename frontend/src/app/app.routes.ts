import { Routes } from '@angular/router';
import { ConsultasComponent } from './pages/consultas/consultas.component';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'consultas' },
  { path: 'consultas', component: ConsultasComponent }
];
