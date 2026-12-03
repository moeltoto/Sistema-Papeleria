DROP DATABASE IF EXISTS bd_papeleria;
CREATE DATABASE bd_papeleria CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bd_papeleria;

-- Tabla USUARIO
CREATE TABLE USUARIO (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Usuario VARCHAR(50) NOT NULL UNIQUE,
    `Contraseña` VARCHAR(255) NOT NULL,
    Rol VARCHAR(20) NOT NULL,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    Estado BOOLEAN DEFAULT TRUE
);

-- Tabla CATEGORIA
CREATE TABLE CATEGORIA (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    `Descripción` VARCHAR(200),
    Estado BOOLEAN DEFAULT TRUE
);

-- Tabla PRODUCTO
CREATE TABLE PRODUCTO (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    precio_compra DECIMAL(10,2) NOT NULL,
    precio_venta DECIMAL(10,2) NOT NULL,
    Stock INT NOT NULL,
    id_categoria INT NOT NULL,
    Estado BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (id_categoria) REFERENCES CATEGORIA(id_categoria)
);

-- Tabla TIPO_PAGO
CREATE TABLE TIPO_PAGO (
    id_tipo_pago INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL,
    Estado BOOLEAN DEFAULT TRUE
);

-- Tabla VENTA
CREATE TABLE VENTA (
    id_venta INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_tipo_pago INT NOT NULL,
    fecha_venta DATETIME DEFAULT CURRENT_TIMESTAMP,
    Total DECIMAL(10,2) NOT NULL,
    Estado VARCHAR(20) DEFAULT 'COMPLETADA',
    FOREIGN KEY (id_usuario) REFERENCES USUARIO(id_usuario),
    FOREIGN KEY (id_tipo_pago) REFERENCES TIPO_PAGO(id_tipo_pago)
);

-- Tabla DETALLE_VENTA
CREATE TABLE DETALLE_VENTA (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_venta INT NOT NULL,
    id_producto INT NOT NULL,
    Cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    Subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_venta) REFERENCES VENTA(id_venta),
    FOREIGN KEY (id_producto) REFERENCES PRODUCTO(id_producto)
);

-- ==========================================
-- DATOS INICIALES DE PRUEBA
-- ==========================================

INSERT INTO USUARIO (Nombre, Usuario, `Contraseña`, Rol) VALUES 
('Carlos Gómez', 'admin', '1234', 'Administrador'),
('Ana Torres', 'trabajador', '1234', 'Trabajador');

INSERT INTO CATEGORIA (Nombre, `Descripción`) VALUES 
('Útiles escolares', 'Cuadernos, lápices, reglas, borradores y mochilas'),
('Escritura', 'Lapiceros, plumones, resaltadores y correctores'),
('Oficina', 'Archivadores, papel bond, engrapadores y clips'),
('Arte y Manualidades', 'Témperas, pinceles, cartulinas y silicona');

INSERT INTO PRODUCTO (Nombre, precio_compra, precio_venta, Stock, id_categoria) VALUES 
('Cuaderno Rayado A4 Stanford 100h', 4.50, 7.00, 35, 1),
('Cuaderno Cuadriculado Loro 100h', 3.20, 5.50, 8, 1),
('Lapicero Faber-Castell Azul', 0.60, 1.20, 100, 2),
('Resaltador Stabilo Boss Amarillo', 2.80, 4.50, 6, 2),
('Millar Papel Bond A4 75g Atlas', 18.00, 25.00, 15, 3),
('Archivador de Palanca Lomo Ancho', 5.00, 8.50, 20, 3),
('Caja de Témperas Artesco x 12', 6.50, 10.00, 12, 4);

INSERT INTO TIPO_PAGO (Nombre) VALUES 
('Efectivo'),
('Tarjeta'),
('Yape'),
('Plin');