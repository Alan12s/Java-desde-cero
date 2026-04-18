# Bases de Datos con Java

## Introducción

Para usar bases de datos con Java, especialmente con Spring Boot, hay varias opciones disponibles. Esta guía te ayudará a elegir.

---

## Bases de datos compatibles

### 1. MySQL

**MySQL** es la base de datos relacional más popular para aplicaciones web.

| Característica | Detalle |
|---------------|---------|
| Tipo | Relacional |
| Licencia | Open Source / Comercial |
| Popularidad | Muy alta |
| Usar cuando | Aplicaciones web, CMS, e-commerce |

**Configuración Spring Boot**:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mibasedatos
spring.datasource.username=root
spring.datasource.password=contraseña
```

### 2. PostgreSQL

**PostgreSQL** es una base de datos relacional avanzada y robusta.

| Característica | Detalle |
|---------------|---------|
| Tipo | Relacional |
| Licencia | Open Source |
| Popularidad | Alta |
| Características | JSON, full-text search, geolocalización |
| Usar cuando | Aplicaciones empresariales, datos complejos |

**Configuración Spring Boot**:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mibasedatos
spring.datasource.username=postgres
spring.datasource.password=contraseña
```

### 3. H2

**H2** es una base de datos en memoria, ideal para desarrollo y testing.

| Característica | Detalle |
|---------------|---------|
| Tipo | Relacional |
| Licencia | Open Source |
| Almacenamiento | Memoria o archivo |
| Usar cuando | Desarrollo, testing, embedding |

**Configuración Spring Boot (memoria)**:
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
```

**Configuración (archivo)**:
```properties
spring.datasource.url=jdbc:h2:file:./data/testdb
spring.h2.console.enabled=true
```

### 4. SQLite

**SQLite** es una base de datos embebida, no requiere servidor.

| Característica | Detalle |
|---------------|---------|
| Tipo | Relacional (embebida) |
| Licencia | Public Domain |
| Tamaño | Muy ligero |
| Usar cuando | Aplicaciones móviles, testing, datos pequeños |

**Dependencia**:
```xml
<dependency>
    <groupId>org.xerial</groupId>
    <artifactId>sqlite-jdbc</artifactId>
    <scope>runtime</scope>
</dependency>
```

### 5. MongoDB (NoSQL)

**MongoDB** es una base de datos de documentos, flexible y escalable.

| Característica | Detalle |
|---------------|---------|
| Tipo | Documentos (NoSQL) |
| Licencia | Open Source |
| Estructura | JSON/BSON |
| Usar cuando | Datos no estructurados, rápido desarrollo |

**Configuración Spring Boot**:
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/mibasedatos
```

---

## ¿Cuál elegir?

### Para desarrollo local

**H2** es ideal porque:
- No requiere instalación
- Se configura en segundos
- Perfecto para testing

### Para producción

| Aplicación | Base de datos recomendada |
|-----------|-------------------|
| Web general | MySQL o PostgreSQL |
| Empresarial | PostgreSQL |
| Embebida | SQLite |
| NoSQL | MongoDB |

### Comparación rápida

| Base de datos | Facilidad | Rendimiento | Características |
|-------------|----------|------------|---------------|
| MySQL | Fácil | Muy bueno | Completo |
| PostgreSQL | Fácil | Muy bueno | Avanzado |
| H2 | Muy fácil | Bueno | Básico |
| SQLite | Muy fácil | Bueno | Limitado |
| MongoDB | Fácil | Bueno | Flexible |

---

## Configuración básica Spring Boot

### pom.xml

```xml
<!-- MySQL -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- PostgreSQL -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- H2 -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

### application.properties

```properties
# MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/mibasedatos
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

---

## Recomendaciones del curso

Para este curso, puedes usar:

| Nivel | Base de datos |
|-------|-------------|
| Básico (development) | H2 (en memoria) |
| Intermedio (testing) | H2 (archivo) |
| Avanzado (producción) | MySQL o PostgreSQL |

---

## Recursos

- MySQL: https://www.mysql.com/
- PostgreSQL: https://www.postgresql.org/
- H2: https://www.h2database.com/
- SQLite: https://www.sqlite.org/
- MongoDB: https://www.mongodb.com/