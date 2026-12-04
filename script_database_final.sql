CREATE DATABASE IF NOT EXISTS peluqueria_sandra_beltran
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE peluqueria_sandra_beltran;

DROP TABLE IF EXISTS servicio;

CREATE TABLE servicio (
                          id_servicio   VARCHAR(40)  NOT NULL PRIMARY KEY,
                          tipo_servicio ENUM('CORTE', 'TINTURADO') NOT NULL,
                          fecha         VARCHAR(10)  NOT NULL,
                          hora          VARCHAR(5)   NOT NULL,
                          estado        ENUM('agendado', 'realizado', 'cancelado') NOT NULL DEFAULT 'agendado',
                          rut           VARCHAR(12)  NOT NULL,
                          nombre        VARCHAR(100) NOT NULL,
                          telefono      INT          NOT NULL,
                          tipo_corte       ENUM('Basico', 'Degradado', 'Capas') NULL,
                          peinado_especial BOOLEAN NOT NULL DEFAULT FALSE,
                          largo_cabello         ENUM('corto', 'medio', 'largo', 'extraLargo') NULL,
                          requiere_decoloracion BOOLEAN NOT NULL DEFAULT FALSE
);

INSERT INTO servicio
(id_servicio, tipo_servicio, fecha, hora, estado,
 rut, nombre, telefono,
 tipo_corte, peinado_especial,
 largo_cabello, requiere_decoloracion)
VALUES

    ('SRV-TEST-0001', 'CORTE', '2026-12-10', '10:30', 'agendado',
     '12.345.678-5', 'María González', 912345678,
     'Degradado', TRUE,
     NULL, FALSE),

    ('SRV-TEST-0002', 'TINTURADO', '2026-12-11', '15:00', 'agendado',
     '18.765.432-7', 'Camila Rojas', 987654321,
     NULL, FALSE,
     'largo', TRUE);



