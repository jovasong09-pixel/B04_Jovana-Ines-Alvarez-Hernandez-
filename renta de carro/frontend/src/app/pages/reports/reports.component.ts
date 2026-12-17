import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../core/api.service';

@Component({
  selector: 'app-reports',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div style="display:grid; grid-template-columns: repeat(3, 1fr); gap:16px; margin-bottom:20px;">
      <div class="card"><h4>Rentas Totales</h4><h2>{{ allRentals.length }}</h2></div>
      <div class="card"><h4>Rentas Activas</h4><h2>{{ activeRentals.length }}</h2></div>
      <div class="card"><h4>Vehículos Disponibles</h4><h2>{{ availableVehicles.length }}</h2></div>
    </div>

    <div class="card">
      <h3>Reporte General de Rentas Realizadas</h3>
      <table>
        <thead><tr><th>ID</th><th>Cliente</th><th>Vehículo</th><th>Inicio</th><th>Fin</th><th>Monto</th><th>Estado</th></tr></thead>
        <tbody>
          <tr *ngFor="let r of allRentals">
            <td>#{{ r.id }}</td>
            <td>{{ r.customer?.fullName }}</td>
            <td>{{ r.vehicle?.brand }} {{ r.vehicle?.model }}</td>
            <td>{{ r.startDate }}</td>
            <td>{{ r.endDate }}</td>
            <td>\${{ r.totalAmount }}</td>
            <td>{{ r.status }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class ReportsComponent implements OnInit {
  private api = inject(ApiService);
  allRentals: any[] = [];
  activeRentals: any[] = [];
  availableVehicles: any[] = [];

  ngOnInit() {
    this.api.getRentals().subscribe(d => this.allRentals = d);
    this.api.getActiveRentals().subscribe(d => this.activeRentals = d);
    this.api.getAvailableVehicles().subscribe(d => this.availableVehicles = d);
  }
}
