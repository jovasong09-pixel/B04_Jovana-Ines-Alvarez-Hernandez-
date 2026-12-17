import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule],
  template: `
    <nav style="background:white; padding:14px 30px; display:flex; justify-content:space-between; align-items:center; border-bottom:2px solid #dcebf7;">
      <strong style="color:#4fa3d9; font-size:18px;">☁️ Axity Car Rental</strong>
      <div style="display:flex; gap:16px;">
        <a routerLink="rentals" routerLinkActive="active" style="text-decoration:none; color:#35475e; font-weight:700;">Rentas y Devoluciones</a>
        <a routerLink="vehicles" routerLinkActive="active" style="text-decoration:none; color:#35475e; font-weight:700;">Vehículos</a>
        <a routerLink="customers" routerLinkActive="active" style="text-decoration:none; color:#35475e; font-weight:700;">Clientes</a>
        <a routerLink="reports" routerLinkActive="active" style="text-decoration:none; color:#35475e; font-weight:700;">Reportes</a>
      </div>
      <div>
        <span style="margin-right:12px; font-size:13px;">👩‍💼 {{ empName }}</span>
        <button class="btn btn-pink" (click)="logout()">Salir</button>
      </div>
    </nav>
    <div style="max-width:1100px; margin:25px auto; padding:0 20px;">
      <router-outlet></router-outlet>
    </div>
  `
})
export class DashboardComponent {
  private router = inject(Router);
  empName = localStorage.getItem('emp_name') || 'Empleado';

  logout() {
    localStorage.clear();
    this.router.navigate(['/login']);
  }
}
