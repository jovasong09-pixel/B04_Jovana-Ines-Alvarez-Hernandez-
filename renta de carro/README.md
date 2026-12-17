# Sistema de Renta de Vehículos - Evaluación Final Academia Axity

Aplicación web desarrollada para administrar la operación diaria de una agencia de renta de autos: registro de clientes, control de la flotilla por categorías, asignación de rentas, devoluciones (con revisión de estado mecánico) y consulta de reportes operativos.

---

## Tecnologías y versiones utilizadas
* **Base de datos:** PostgreSQL 17 (levantada localmente con Docker Compose)
* **Backend:** Java 21, Spring Boot 4.0.1, Spring Security + JWT (`jjwt 0.12.6`), Spring Data JPA y Maven
* **Frontend:** Angular 19 (Standalone Components, TypeScript y CSS personalizado)
* **Pruebas:** JUnit 5 y Mockito

*(Nota: Se utilizaron Spring Boot 4.0.1 y Angular 19 por estabilidad de dependencias en el entorno local).*

---

## Arquitectura y decisiones de diseño
Para mantener el código ordenado y fácil de mantener, dividí el backend por capas de responsabilidad:
* **Controller / Service / Repository:** Los controladores solo reciben las peticiones HTTP y validan los datos; toda la lógica de negocio (cálculo de tarifas, bloqueo de autos rentados o con fallas, cambio de estados) vive en los servicios.
* **DTOs:** Usé objetos de transferencia (`LoginRequest`, `CustomerDTO`, `VehicleDTO`, `RentalRequest`, `ReturnRequest`) para no exponer directamente las entidades de la base de datos.
* **Manejo global de errores:** Implementé `@RestControllerAdvice` para capturar errores de validación y reglas de negocio en un solo lugar y devolver mensajes claros al frontend.
* **Seguridad Stateless con JWT:** Al no manejar sesiones en servidor, cada petición protegida valida el token en el filtro `JwtAuthenticationFilter` verificando que el usuario tenga el rol `EMPLOYEE`.

---

## Cómo levantar el proyecto en local

### 1. Base de datos (Docker)
Entrar a la carpeta `database` y levantar el contenedor de PostgreSQL. La primera vez ejecutará automáticamente los scripts `ddl.sql` y `dml.sql`:
```bash
cd database
docker-compose up -d
```

### 2. Backend (Spring Boot)
Desde la carpeta `backend`, ejecutar el proyecto con Maven:
```bash
cd backend
mvn spring-boot:run
```
La API quedará escuchando en `http://localhost:8080`.

### 3. Frontend (Angular)
Desde la carpeta `frontend`, instalar dependencias y levantar el servidor de desarrollo:
```bash
cd frontend
npm install
npm start
```
Abrir en el navegador: `http://localhost:4200`.

---

## Datos de acceso y guía rápida de pruebas

* **Número de empleado:** `EMP-001`
* **Contraseña:** `cinnamoroll12`

### Escenarios para probar:
1. **Login:** Ingresar con `EMP-001` y verificar que se guarde el JWT para navegar por las pantallas.
2. **Vehículos:** Revisar los 5 autos precargados (4 disponibles y 1 marcado con `FALLA_MECANICA`). Se puede dar de alta un auto nuevo o marcar como reparado el que tiene falla.
3. **Clientes:** Consultar los clientes existentes o registrar uno nuevo con todos sus datos.
4. **Nueva Renta:** Seleccionar un cliente, un auto disponible y las fechas de inicio y fin. El sistema calcula el total por día y cambia el estado del auto a `RENTADO`.
5. **Devolución:** En la tabla de rentas activas, probar **Devolver OK** (el auto regresa a `DISPONIBLE`) o **Devolver c/ Falla** (el auto pasa a `FALLA_MECANICA` y deja de aparecer en el selector de rentas).
6. **Reportes:** Verificar los contadores generales y el historial de operaciones.
7. **Pruebas unitarias:** Ejecutar `mvn test` dentro de `backend/` para correr los tests de `RentalServiceTest`.
