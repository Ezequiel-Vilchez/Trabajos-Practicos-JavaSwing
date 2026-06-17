
CREATE DATABASE IF NOT EXISTS empresa_db;
USE empresa_db;

CREATE TABLE IF NOT EXISTS departamentos (
    id_depto    INT AUTO_INCREMENT PRIMARY KEY,
    nombre_depto VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS empleados (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    nombre           VARCHAR(100) NOT NULL,
    id_departamento  INT NOT NULL,
    fotografia       VARCHAR(300) NULL,
    CONSTRAINT fk_departamento
        FOREIGN KEY (id_departamento)
        REFERENCES departamentos(id_depto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

INSERT INTO departamentos (nombre_depto) VALUES
    ('Recursos Humanos'),
    ('Sistemas'),
    ('Finanzas'),
    ('Marketing'),
    ('Operaciones');

INSERT INTO empleados (nombre, id_departamento, fotografia) VALUES
    ('Ana García',     1, NULL),
    ('Carlos Pérez',   2, NULL),
    ('Laura Rodríguez',3, NULL);

SELECT e.id, e.nombre, d.nombre_depto, e.fotografia
FROM empleados e
JOIN departamentos d ON e.id_departamento = d.id_depto;
