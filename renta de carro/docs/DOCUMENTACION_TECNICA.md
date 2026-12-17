# Documentación Técnica y Análisis Previo
**Proyecto:** Sistema de Renta de Vehículos (Academia Axity)  
**Autora:** Jovana Ines Álvarez Hernández

---

## 1. Análisis de requerimientos y reglas del negocio
El sistema está pensado para operar desde el mostrador de la agencia con un único perfil de usuario (`EMPLOYEE`). Los puntos principales que se definieron antes de programar fueron:

1. **Acceso protegido:** Ninguna consulta o registro puede hacerse sin iniciar sesión y enviar el token JWT en el header `Authorization`.
2. **Control de flotilla:** Los vehículos se agrupan en categorías (`Económico`, `Sedán`, `SUV`). Cada auto maneja tres posibles estados: `DISPONIBLE`, `RENTADO` y `FALLA_MECANICA`.
3. **Restricción de renta:** Si un auto está `RENTADO` o tiene `FALLA_MECANICA`, el backend bloquea cualquier intento de asignarlo a una nueva renta.
4. **Cálculo de tarifa:** El costo total se obtiene multiplicando los días de renta (mínimo 1 día) por la tarifa diaria del vehículo.
5. **Flujo de devolución:** Al cerrar una renta (`FINALIZADA`), el empleado indica si el auto regresó bien o con alguna falla mecánica para actualizar su disponibilidad al instante.

---

## 2. Arquitectura por bloques
El flujo de comunicación entre las 3 capas del sistema funciona de la siguiente manera:

```text
+---------------------------------------------------------------+
|                  FRONTEND (Angular 19 - Puerto 4200)          |
|   Login | Rentas y Devoluciones | Vehículos | Clientes | Rep. |
+-------------------------------+-------------------------------+
                                |
                    Peticiones REST (JSON + JWT)
                                |
                                v
+---------------------------------------------------------------+
|               BACKEND (Spring Boot - Puerto 8080)             |
|  [JwtAuthenticationFilter] -> [Controllers] -> [Services]     |
|                                                    |          |
|                                             [Repositories]    |
+-------------------------------+-------------------------------+
                                |
                           JDBC / SQL
                                |
                                v
+---------------------------------------------------------------+
|             BASE DE DATOS (Docker PostgreSQL 17)              |
|    employees | customers | categories | vehicles | rentals    |
+---------------------------------------------------------------+
```

---

## 3. Diseño de Base de Datos (Modelo Relacional)
Se diseñaron 5 tablas normalizadas:
* `categories (1) ---> (N) vehicles`: Una categoría agrupa varios vehículos.
* `customers (1) ---> (N) rentals`: Un cliente puede realizar varias rentas en el tiempo.
* `vehicles (1) ---> (N) rentals`: Un vehículo tiene un historial de rentas.
* `employees (1) ---> (N) rentals`: Cada operación queda registrada bajo el empleado que la atendió.

---

## 4. Lógica principal (Pseudocódigo)

### Proceso de Renta
```text
INICIO registrarRenta(clienteId, vehiculoId, empleadoNumero, fechaInicio, fechaFin)
    validar que existan cliente, vehículo y empleado
    SI vehiculo.status != "DISPONIBLE" ENTONCES
        lanzar error "El vehículo no está disponible"
    FIN SI
    SI fechaFin < fechaInicio ENTONCES
        lanzar error "Fechas inválidas"
    FIN SI

    dias = calcularDias(fechaInicio, fechaFin)
    SI dias <= 0 ENTONCES dias = 1

    total = dias * vehiculo.dailyRate
    vehiculo.status = "RENTADO"
    guardar renta con status = "ACTIVA" y monto = total
FIN
```

### Proceso de Devolución
```text
INICIO registrarDevolucion(rentaId, fechaReal, tieneFallaMecanica, notas)
    buscar renta por rentaId
    SI renta.status != "ACTIVA" ENTONCES
        lanzar error "La renta ya estaba cerrada"
    FIN SI

    renta.actualReturnDate = fechaReal
    renta.status = "FINALIZADA"
    renta.returnNotes = notas

    SI tieneFallaMecanica == VERDADERO ENTONCES
        vehiculo.status = "FALLA_MECANICA"
    SINO
        vehiculo.status = "DISPONIBLE"
    FIN SI

    guardar renta y vehículo
FIN
```
