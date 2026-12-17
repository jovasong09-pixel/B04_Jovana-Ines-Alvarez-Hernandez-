-- ==========================================================
-- SCRIPT DML - DATOS INICIALES PERSONALIZADOS
-- ==========================================================

-- Usuario: EMP-001 | Contrasena: cinnamoroll12
INSERT INTO employees (employee_number, full_name, birth_date, phone, password, role) VALUES
('EMP-001', 'Jovana Ines Álvarez Hernández', '2002-03-06', '5512345678', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'EMPLOYEE');

INSERT INTO categories (name, description, base_daily_rate) VALUES
('Económico', 'Autos compactos, chic y prácticos para la ciudad', 700.00),
('Sedán', 'Autos elegantes, cómodos y con estilo para todo tipo de trayecto', 1050.00),
('SUV', 'Camionetas amplias, sofisticadas y súper cómodas', 1550.00);

INSERT INTO vehicles (category_id, brand, model, year, license_plate, daily_rate, features, status) VALUES
(1, 'Fiat', '500 Dolcevita', 2024, 'CIN-500-A', 750.00, 'Rosa Pastel, Techo panorámico, Automático, Apple CarPlay', 'DISPONIBLE'),
(1, 'MINI', 'Cooper Iconic', 2024, 'MNI-001-B', 850.00, 'Blanco Perla con techo rosa, Interiores de piel clara, Iluminación ambiental', 'DISPONIBLE'),
(2, 'Volkswagen', 'Beetle Pink Edition', 2023, 'BTL-777-C', 1050.00, 'Rosa Metálico, Rines retro cromados, Pantalla táctil, Automático', 'DISPONIBLE'),
(2, 'Mercedes-Benz', 'Clase A 200', 2024, 'MBZ-200-D', 1350.00, 'Blanco Polar, Luces ambientales LED rosa/lila, Asientos deportivos', 'FALLA_MECANICA'),
(3, 'Range Rover', 'Evoque', 2024, 'RNG-999-E', 1650.00, 'Oro Rosa (Rose Gold), Techo cristal, Cámara 360°, Piel beige', 'DISPONIBLE');

INSERT INTO customers (full_name, address, birth_date, phone) VALUES
('Laura Gómez Pérez', 'Av. Adolfo López Mateos 45, Atizapán de Zaragoza', '1992-03-10', '5544332211'),
('Roberto Sánchez Díaz', 'Calle Hidalgo 120, Tlalnepantla', '1988-11-28', '5599887766');
