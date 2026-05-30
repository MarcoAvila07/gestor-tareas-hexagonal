# Gestor de Tareas con Arquitectura Hexagonal

Aplicación web desarrollada con React, Spring Boot y MySQL aplicando Arquitectura Hexagonal, Código Limpio y principios SOLID.

## Tecnologías

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- React
- Vite
- Axios

## Funcionalidades

- Crear tareas
- Listar tareas
- Marcar tareas como completadas
- Eliminar tareas

## Arquitectura Hexagonal

El proyecto separa el código en tres capas:

### Dominio

Contiene el modelo principal `Tarea` y las reglas del negocio.

### Aplicación

Contiene los servicios y casos de uso.

### Infraestructura

Contiene los controladores REST, repositorios JPA y conexión con MySQL.

## Ejecución del backend

```bash
cd backend
mvnw.cmd spring-boot:run