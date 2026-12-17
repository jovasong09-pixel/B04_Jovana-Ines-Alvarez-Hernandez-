import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ApiService } from '../../core/api.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div style="min-height:100vh; display:flex; align-items:center; justify-content:center; background: linear-gradient(135deg, #d7efff, #ffe6f2);">
      <div class="card" style="width:380px; text-align:center;">
        <h2 style="color:#4fa3d9; margin-bottom:4px;">☁️ Axity Car Rental</h2>
        <p style="font-size:13px; color:#6b7c93; margin-bottom:20px;">Acceso exclusivo para Empleados</p>
        <form (ngSubmit)="onLogin()">
          <input type="text" [(ngModel)]="employeeNumber" name="emp" placeholder="Número de empleado (EMP-001)" required>
          <input type="password" [(ngModel)]="password" name="pass" placeholder="Contraseña" required>
          <button type="submit" class="btn btn-primary" style="width:100%;">Iniciar Sesión</button>
        </form>
        <p *ngIf="error" style="color:#e11d48; font-size:13px; margin-top:12px;">{{ error }}</p>
      </div>
    </div>
  `
})
export class LoginComponent {
  private api = inject(ApiService);
  private router = inject(Router);
  employeeNumber = 'EMP-001';
  password = '';
  error = '';

  onLogin() {
    this.api.login({ employeeNumber: this.employeeNumber, password: this.password }).subscribe({
      next: (res) => {
        localStorage.setItem('jwt_token', res.token);
        localStorage.setItem('emp_name', res.fullName);
        this.router.navigate(['/app']);
      },
      error: () => this.error = 'Credenciales incorrectas'
    });
  }
}
