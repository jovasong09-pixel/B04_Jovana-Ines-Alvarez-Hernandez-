import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  private baseUrl = 'http://localhost:8080/api';

  login(data: any) { return this.http.post<any>(`${this.baseUrl}/auth/login`, data); }

  getVehicles() { return this.http.get<any[]>(`${this.baseUrl}/vehicles`); }
  getAvailableVehicles() { return this.http.get<any[]>(`${this.baseUrl}/vehicles/available`); }
  getCategories() { return this.http.get<any[]>(`${this.baseUrl}/vehicles/categories`); }
  createVehicle(data: any) { return this.http.post<any>(`${this.baseUrl}/vehicles`, data); }
  updateVehicleStatus(id: number, status: string) {
    return this.http.put<any>(`${this.baseUrl}/vehicles/${id}/status`, { status });
  }

  getCustomers() { return this.http.get<any[]>(`${this.baseUrl}/customers`); }
  createCustomer(data: any) { return this.http.post<any>(`${this.baseUrl}/customers`, data); }

  getRentals() { return this.http.get<any[]>(`${this.baseUrl}/rentals`); }
  getActiveRentals() { return this.http.get<any[]>(`${this.baseUrl}/rentals/active`); }
  createRental(data: any) { return this.http.post<any>(`${this.baseUrl}/rentals`, data); }
  returnRental(id: number, data: any) { return this.http.put<any>(`${this.baseUrl}/rentals/${id}/return`, data); }
}
