CREATE DATABASE empresa;

USE empresa;

CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    departamento VARCHAR(100)
);

INSERT INTO empleados(nombre, departamento)
VALUES
('Juan Perez', 'Informatica'),
('Maria Lopez', 'Contabilidad'),
('Carlos Mora', 'Recursos Humanos');