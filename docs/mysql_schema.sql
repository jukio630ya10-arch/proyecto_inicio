-- =============================================================
-- SCRIPT COMPLETO MYSQL - PROYECTO SESION7-THYMELEAF3
-- Crea tablas para:
--   1) Módulo original: usuarios / ventas / detalle de venta
--   2) Módulo inventario: categorías / productos / movimientos / usuarios_sistema
-- =============================================================

CREATE DATABASE IF NOT EXISTS ventas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ventas_db;

-- =============================
-- 1) MÓDULO ORIGINAL (VENTAS)
-- =============================

CREATE TABLE IF NOT EXISTS usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    nombre VARCHAR(255) NOT NULL,
    activo INT DEFAULT 0,
    creado_en DATETIME NULL,
    actualizado_en DATETIME NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS venta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    total DECIMAL(10,2) NOT NULL DEFAULT 0,
    cliente VARCHAR(255) NOT NULL,
    usuario_id BIGINT NOT NULL,
    activo INT DEFAULT 0,
    CONSTRAINT fk_venta_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuario(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS venta_detalle (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    producto VARCHAR(255) NOT NULL,
    cantidad INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    venta_id BIGINT NOT NULL,
    CONSTRAINT fk_venta_detalle_venta
        FOREIGN KEY (venta_id) REFERENCES venta(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- =================================
-- 2) MÓDULO INVENTARIO (NUEVO)
-- =================================

CREATE TABLE IF NOT EXISTS categoria (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS usuario_sistema (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    rol VARCHAR(30) NOT NULL,
    activo TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS producto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    categoria_id BIGINT NOT NULL,
    stock_actual INT NOT NULL DEFAULT 0,
    stock_minimo INT NOT NULL DEFAULT 1,
    precio_unitario DECIMAL(10,2) NOT NULL,
    activo TINYINT(1) NOT NULL DEFAULT 1,
    CONSTRAINT fk_producto_categoria
        FOREIGN KEY (categoria_id) REFERENCES categoria(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS movimiento_inventario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    producto_id BIGINT NOT NULL,
    tipo ENUM('ENTRADA','SALIDA') NOT NULL,
    cantidad INT NOT NULL,
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    usuario_id BIGINT NOT NULL,
    observacion VARCHAR(255),
    CONSTRAINT chk_cantidad_positiva CHECK (cantidad > 0),
    CONSTRAINT fk_movimiento_producto
        FOREIGN KEY (producto_id) REFERENCES producto(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_movimiento_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuario_sistema(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- =============================
-- DATOS INICIALES (opcionales)
-- =============================

INSERT INTO categoria(nombre, descripcion)
SELECT 'Electrónica', 'Dispositivos y accesorios'
WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Electrónica');

INSERT INTO categoria(nombre, descripcion)
SELECT 'Oficina', 'Suministros de oficina'
WHERE NOT EXISTS (SELECT 1 FROM categoria WHERE nombre = 'Oficina');

INSERT INTO usuario_sistema(username, password_hash, rol, activo)
SELECT 'admin', 'HASH_DE_EJEMPLO', 'ADMIN', 1
WHERE NOT EXISTS (SELECT 1 FROM usuario_sistema WHERE username = 'admin');
