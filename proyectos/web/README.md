# Proyecto Web: Aplicación con Spring Boot

## Descripción

Este es un proyecto web completo usando Spring Boot con Thymeleaf y base de datos.

## Tecnologías

- Spring Boot 3.x
- Spring Data JPA
- Thymeleaf
- Bootstrap 5
- MySQL o H2

## Estructura

```
src/main/
├── java/com/proyecto/
│   ├── ProyectoApplication.java
│   ├── controller/
│   ├── service/
│   ├── repository/
│   └── entity/
└── resources/
    ├── templates/
    ├── static/css/
    └── application.properties
```

## Funcionalidades

- CRUD de productos
- Diseño con Bootstrap
- Persistencia en base de datos

## Ejecutar

```bash
mvn spring-boot:run
```

Abrir http://localhost:8080