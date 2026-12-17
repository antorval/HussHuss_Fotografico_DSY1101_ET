-- 1. Creación y selección de la base de datos
DROP DATABASE IF EXISTS huss_huss_photos;
CREATE DATABASE huss_huss_photos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE huss_huss_photos;

-- 2. Tabla de Clientes
CREATE TABLE cliente (
                         codigo_cliente VARCHAR(20) PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL,
                         rut VARCHAR(20) NOT NULL,
                         telefono INT NOT NULL,
                         correo VARCHAR(100) NOT NULL
);

-- 3. Tabla de Sesiones Fotográficas
-- id_tipo: 1 = Evento | 2 = Productos | 3 = Retrato
CREATE TABLE sesion_fotografica (
                                    codigo VARCHAR(20) PRIMARY KEY,
                                    descripcion VARCHAR(255) NOT NULL,
                                    fecha_registro DATE NOT NULL,
                                    estado VARCHAR(50) NOT NULL,
                                    cliente VARCHAR(100) NOT NULL,
                                    lugar VARCHAR(100) NOT NULL,
                                    costo_base INT NOT NULL,

    -- Campos específicos de SesionEvento (id_tipo = 1)
                                    cant_fotografos INT NULL,
                                    cobertura VARCHAR(100) NULL,
                                    horas INT NULL,
                                    cant_fotos_editadas INT NULL,

    -- Campos específicos de SesionProductos (id_tipo = 2)
                                    prod_fotografiados INT NULL,
                                    fondos_utilizados VARCHAR(100) NULL,
                                    costo_fondo INT NULL,

    -- Campos específicos de SesionRetrato (id_tipo = 3)
                                    participantes INT NULL,

    -- Discriminador de subclase
                                    id_tipo INT NOT NULL
);

-- 4. Datos de prueba (Clientes)
INSERT INTO cliente (codigo_cliente, nombre, rut, telefono, correo) VALUES
                                                                        ('CL-0001', 'Carlos Abarzúa', '18456789', 987654321, 'carlos.abarzua@email.com'),
                                                                        ('CL-0002', 'Ronald Villalobos', '17543210', 923456789, 'ronald.villalobos@email.com'),
                                                                        ('CL-0003', 'Orlando Sepúlveda', '19234567', 912345678, 'orlando.sepulveda@email.com');

-- 5. Datos de prueba (Sesiones Fotográficas)
INSERT INTO sesion_fotografica (
    codigo, descripcion, fecha_registro, estado, cliente, lugar, costo_base,
    cant_fotografos, cobertura, horas, cant_fotos_editadas, id_tipo
) VALUES (
             'SES-001', 'Matrimonio Civil y Recepción', '2026-12-10', 'Confirmada', 'Carlos Abarzúa', 'Exterior', 350000,
             2, 'Completa', 6, 120, 1
         );

INSERT INTO sesion_fotografica (
    codigo, descripcion, fecha_registro, estado, cliente, lugar, costo_base,
    prod_fotografiados, fondos_utilizados, costo_fondo, id_tipo
) VALUES (
             'SES-002', 'Catálogo Temporada Verano 2027', '2026-12-12', 'En Proceso', 'Ronald Villalobos', 'Estudio', 180000,
             25, 'Blanco', 30000, 2
         );

INSERT INTO sesion_fotografica (
    codigo, descripcion, fecha_registro, estado, cliente, lugar, costo_base,
    participantes, cant_fotos_editadas, id_tipo
) VALUES (
             'SES-003', 'Book Profesional Ejecutivo', '2026-12-15', 'Pendiente', 'Orlando Sepúlveda', 'Interior', 95000,
             1, 15, 3
         );