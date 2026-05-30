CREATE DATABASE IF NOT EXISTS gestor_tareas_db;

USE gestor_tareas_db;

CREATE TABLE IF NOT EXISTS tareas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    completada BIT NOT NULL,
    descripcion VARCHAR(255),
    fecha_creacion DATETIME(6),
    titulo VARCHAR(255),
    PRIMARY KEY (id)
);