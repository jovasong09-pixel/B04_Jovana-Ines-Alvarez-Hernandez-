import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../core/api.service';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h3>Registrar Cliente</h3>
      <form (ngSubmit)="save()" style="display:grid; grid-template-columns: repeat(2, 1fr); gap:12px;">
        <input [(ngModel)]="form.fullName" name="name" placeholder="Nombre completo" required>
        <input [(ngModel)]="form.address" name="addr" placeholder="Dirección completa" required>
        <input type="date" [(ngModel)]="form.birthDate" name="dob" required>
        <input [(ngModel)]="form.phone" name="phone" placeholder="Teléfono" required>
        <button type="submit" class="btn btn-primary" style="grid-column: span 2;">Guardar Cliente</button>
      </form>
    </div>

    <div class="card">
      <h3>Directorio de Clientes</h3>
      <table>
        <thead><tr><th>Nombre</th><th>Dirección</th><th>Fecha Nacimiento</th><th>Teléfono</th></tr></thead>
        <tbody>
          <tr *ngFor="let c of customers">
            <td>{{ c.fullName }}</td><td>{{ c.address }}</td><td>{{ c.birthDate }}</td><td>{{ c.phone }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class CustomersComponent implements OnInit {
  private api = inject(ApiService);
  customers: any[] = [];
  form = { fullName: '', address: '', birthDate: '', phone: '' };

  ngOnInit() { this.load(); }
  load() { this.api.getCustomers().subscribe(d => this.customers = d); }
  save() {
    this.api.createCustomer(this.form).subscribe(() => {
      this.form = { fullName: '', address: '', birthDate: '', phone: '' };
      this.load();
    });
  }
}
