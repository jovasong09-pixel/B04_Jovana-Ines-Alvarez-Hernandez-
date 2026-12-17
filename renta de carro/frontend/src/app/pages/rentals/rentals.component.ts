import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../core/api.service';

@Component({
  selector: 'app-rentals',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h3>Nueva Renta de Vehículo</h3>
      <form (ngSubmit)="rent()" style="display:grid; grid-template-columns: repeat(2, 1fr); gap:12px;">
        <div>
          <label>Cliente</label>
          <select [(ngModel)]="rentalForm.customerId" name="cust" required>
            <option *ngFor="let c of customers" [value]="c.id">{{ c.fullName }}</option>
          </select>
        </div>
        <div>
          <label>Vehículo Disponible</label>
          <select [(ngModel)]="rentalForm.vehicleId" name="veh" required>
            <option *ngFor="let v of availableVehicles" [value]="v.id">{{ v.brand }} {{ v.model }} (\${{ v.dailyRate }}/día)</option>
          </select>
        </div>
        <div>
          <label>Fecha Inicio</label>
          <input type="date" [(ngModel)]="rentalForm.startDate" name="start" required>
        </div>
        <div>
          <label>Fecha Fin</label>
          <input type="date" [(ngModel)]="rentalForm.endDate" name="end" required>
        </div>
        <button type="submit" class="btn btn-primary" style="grid-column: span 2;">Confirmar Renta</button>
      </form>
      <p *ngIf="msg" style="color:#4fa3d9; font-weight:700;">{{ msg }}</p>
    </div>

    <div class="card">
      <h3>Rentas Activas (Pendientes de Devolución)</h3>
      <table>
        <thead><tr><th>Cliente</th><th>Vehículo</th><th>Periodo</th><th>Total</th><th>Devolución</th></tr></thead>
        <tbody>
          <tr *ngFor="let r of activeRentals">
            <td>{{ r.customer?.fullName }}</td>
            <td>{{ r.vehicle?.brand }} {{ r.vehicle?.model }} ({{ r.vehicle?.licensePlate }})</td>
            <td>{{ r.startDate }} al {{ r.endDate }}</td>
            <td>\${{ r.totalAmount }}</td>
            <td>
              <button class="btn btn-primary" (click)="returnCar(r.id, false)" style="margin-right:6px;">Devolver OK</button>
              <button class="btn btn-pink" (click)="returnCar(r.id, true)">Devolver c/ Falla</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class RentalsComponent implements OnInit {
  private api = inject(ApiService);
  customers: any[] = [];
  availableVehicles: any[] = [];
  activeRentals: any[] = [];
  rentalForm: any = { customerId: null, vehicleId: null, startDate: '', endDate: '' };
  msg = '';

  ngOnInit() { this.load(); }

  load() {
    this.api.getCustomers().subscribe(d => this.customers = d);
    this.api.getAvailableVehicles().subscribe(d => this.availableVehicles = d);
    this.api.getActiveRentals().subscribe(d => this.activeRentals = d);
  }

  rent() {
    this.api.createRental(this.rentalForm).subscribe({
      next: () => { this.msg = 'Renta registrada con éxito'; this.load(); },
      error: (e) => this.msg = e.error?.message || 'Error al registrar renta'
    });
  }

  returnCar(id: number, hasFailure: boolean) {
    const today = new Date().toISOString().split('T')[0];
    this.api.returnRental(id, {
      actualReturnDate: today,
      hasMechanicalFailure: hasFailure,
      returnNotes: hasFailure ? 'Reportado con falla mecánica al entregar' : 'Entregado en buen estado'
    }).subscribe(() => this.load());
  }
}
