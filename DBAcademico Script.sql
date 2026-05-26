drop database if exists dbacademico;
create database if not exists dbAcademico;
use dbAcademico;

create table if not exists Persona(
idPersona	int AUTO_INCREMENT primary key,
nombre		varchar(100),
apellidos 	varchar(100)
);

INSERT IGNORE INTO Persona (nombre, apellidos)
VALUES
('Juan', 'Pérez López'),
('María', 'Gómez Sánchez'),
('Carlos', 'Ramírez Torres'),
('Ana', 'Fernández Díaz'),
('Luis', 'Martínez Castro');
