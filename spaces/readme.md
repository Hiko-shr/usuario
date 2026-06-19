-- Crear la base de datos para Spaces
CREATE DATABASE IF NOT EXISTS spaces_db;
USE spaces_db;

-- 1. Crear tabla de Roles
CREATE TABLE roles (
    id_rol BIGINT AUTO_INCREMENT PRIMARY KEY,
    name_rol VARCHAR(100) NOT NULL
);

-- 2. Crear tabla de Usuarios
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    sucursal_id BIGINT NULL,
    id_rol BIGINT NOT NULL,
    CONSTRAINT fk_usuario_rol FOREIGN KEY (id_rol) REFERENCES roles(id_rol)
);

-- 3. Insertar datos de prueba iniciales
INSERT INTO roles (name_rol) VALUES ('ADMIN'), ('CLIENTE');

-- Insertamos un usuario vinculado al rol 2 (CLIENTE)
INSERT INTO usuarios (nombre, email, password, sucursal_id, id_rol) 
VALUES ('Hileo Hernandez', 'hileo@correo.com', 'pass123', 1, 2);