import { Routes } from '@angular/router';
import { LoginComponent } from './pages/login/login.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { VehiclesComponent } from './pages/vehicles/vehicles.component';
import { CustomersComponent } from './pages/customers/customers.component';
import { RentalsComponent } from './pages/rentals/rentals.component';
import { ReportsComponent } from './pages/reports/reports.component';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  {
    path: 'app',
    component: DashboardComponent,
    children: [
      { path: '', redirectTo: 'rentals', pathMatch: 'full' },
      { path: 'vehicles', component: VehiclesComponent },
      { path: 'customers', component: CustomersComponent },
      { path: 'rentals', component: RentalsComponent },
      { path: 'reports', component: ReportsComponent }
    ]
  }
];
