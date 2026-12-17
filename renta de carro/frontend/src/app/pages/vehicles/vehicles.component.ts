import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../core/api.service';

@Component({
  selector: 'app-vehicles',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h3>Registrar Nuevo Vehículo</h3>
      <form (ngSubmit)="save()" style="display:grid; grid-template-columns: repeat(3, 1fr); gap:12px;">
        <select [(ngModel)]="form.categoryId" name="cat" required>
          <option *ngFor="let c of categories" [value]="c.id">{{ c.name }}</option>
        </select>
        <input [(ngModel)]="form.brand" name="brand" placeholder="Marca" required>
        <input [(ngModel)]="form.model" name="model" placeholder="Modelo" required>
        <input type="number" [(ngModel)]="form.year" name="year" placeholder="Año" required>
        <input [(ngModel)]="form.licensePlate" name="plate" placeholder="Placa" required>
        <input type="number" [(ngModel)]="form.dailyRate" name="rate" placeholder="Tarifa diaria ($)" required>
        <input [(ngModel)]="form.features" name="feat" placeholder="Características" style="grid-column: span 2;">
        <button type="submit" class="btn btn-primary">Guardar Vehículo</button>
      </form>
    </div>

    <div class="card">
      <h3>Flotilla de Vehículos</h3>
      <table>
        <thead>
          <tr><th>Auto</th><th>Categoría</th><th>Placa</th><th>Tarifa/Día</th><th>Estado</th><th>Acción</th></tr>
        </thead>
        <tbody>
          <tr *ngFor="let v of vehicles">
            <td><strong>{{ v.brand }} {{ v.model }}</strong> ({{ v.year }})<br><small>{{ v.features }}</small></td>
            <td>{{ v.category?.name }}</td>
            <td>{{ v.licensePlate }}</td>
            <td>\${{ v.dailyRate }}</td>
            <td>
              <span class="badge" [ngClass]="{
                'badge-ok': v.status === 'DISPONIBLE',
                'badge-rent': v.status === 'RENTADO',
                'badge-err': v.status === 'FALLA_MECANICA'
              }">{{ v.status }}</span>
            </td>
            <td>
              <button *ngIf="v.status === 'FALLA_MECANICA'" class="btn btn-pink" (click)="repair(v.id)">Reparar</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class VehiclesComponent implements OnInit {
  private api = inject(ApiService);
  vehicles: any[] = [];
  categories: any[] = [];
  form: any = { categoryId: 1, brand: '', model: '', year: 2024, licensePlate: '', dailyRate: 800, features: '' };

  ngOnInit() { this.load(); }

  load() {
    this.api.getVehicles().subscribe(d => this.vehicles = d);
    this.api.getCategories().subscribe(d => this.categories = d);
  }

  save() {
    this.api.createVehicle(this.form).subscribe(() => { this.load(); });
  }

  repair(id: number) {
    this.api.updateVehicleStatus(id, 'DISPONIBLE').subscribe(() => this.load());
  }
}
