-- Script para crear la base de datos de biblioteca
-- Ejecutar este script en MySQL antes de usar la aplicación

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS biblioteca;

-- Seleccionar la base de datos
USE biblioteca;

-- Crear tabla de libros
CREATE TABLE IF NOT EXISTS libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    anio_publicacion INT,
    disponible BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertar datos de ejemplo
INSERT INTO libros (titulo, autor, anio_publicacion, disponible) VALUES
('Cien años de soledad', 'Gabriel García Márquez', 1967, TRUE),
('Don Quijote', 'Miguel de Cervantes', 1605, TRUE),
('1984', 'George Orwell', 1949, FALSE),
('El Quijote', 'Miguel de Cervantes', 1615, TRUE),
('Orgullo y Prejuicio', 'Jane Austen', 1813, TRUE),
('Jane Eyre', 'Charlotte Brontë', 1847, TRUE),
('Crimen y Castigo', 'Fiódor Dostoyevski', 1866, FALSE),
('El Proceso', 'Franz Kafka', 1925, TRUE);

-- Crear índice para búsquedas rápidas por título
CREATE INDEX idx_titulo ON libros(titulo);
CREATE INDEX idx_autor ON libros(autor);

-- Mostrar estructura de la tabla
DESCRIBE libros;

-- Mostrar datos insertados
SELECT * FROM libros;
