-- ==========================================================
-- SCRIPT DDL - SISTEMA DE RENTA DE VEHICULOS (POSTGRESQL 17)
-- ==========================================================

CREATE TABLE employees (
    id SERIAL PRIMARY KEY,
    employee_number VARCHAR(20) NOT NULL UNIQUE,
    full_name VARCHAR(150) NOT NULL,
    birth_date DATE NOT NULL,
    phone VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'EMPLOYEE' CHECK (role = 'EMPLOYEE'),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE customers (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    address VARCHAR(255) NOT NULL,
    birth_date DATE NOT NULL,
    phone VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    base_daily_rate NUMERIC(10, 2) NOT NULL CHECK (base_daily_rate > 0)
);

CREATE TABLE vehicles (
    id SERIAL PRIMARY KEY,
    category_id INT NOT NULL,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    year INT NOT NULL CHECK (year >= 1990),
    license_plate VARCHAR(15) NOT NULL UNIQUE,
    daily_rate NUMERIC(10, 2) NOT NULL CHECK (daily_rate > 0),
    features VARCHAR(255),
    status VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE'
        CHECK (status IN ('DISPONIBLE', 'RENTADO', 'FALLA_MECANICA')),
    CONSTRAINT fk_vehicle_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE rentals (
    id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL,
    vehicle_id INT NOT NULL,
    employee_id INT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    actual_return_date DATE,
    total_amount NUMERIC(10, 2) NOT NULL CHECK (total_amount >= 0),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVA'
        CHECK (status IN ('ACTIVA', 'FINALIZADA')),
    return_notes VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_rental_customer FOREIGN KEY (customer_id) REFERENCES customers(id),
    CONSTRAINT fk_rental_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicles(id),
    CONSTRAINT fk_rental_employee FOREIGN KEY (employee_id) REFERENCES employees(id),
    CONSTRAINT chk_rental_dates CHECK (end_date >= start_date)
);
