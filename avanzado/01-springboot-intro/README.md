# Introducción a Spring Boot

## Índice
1. [¿Qué es Spring?](#qué-es-spring)
2. [¿Qué es Spring Boot?](#qué-es-spring-boot)
3. [¿Por qué usar Spring Boot?](#por-qué-usar-spring-boot)
4. [Instalación](#instalación)
5. [Crear un proyecto](#crear-un-proyecto)
6. [Estructura del proyecto](#estructura-del-proyecto)
7. [Annotations básicas](#annotations-básicas)
8. [Tu primera aplicación](#tu-primera-aplicación)
9. [Ejecutar la aplicación](#ejecutar-la-aplicación)
10. [Próximos pasos](#próximos-pasos)

---

## ¿Qué es Spring?

**Spring Framework** es un framework de código abierto para desarrollar aplicaciones empresariales en Java. Proporciona:
- Inyección de dependencias
- Programación orientada a aspectos
- Seguridad
- Acceso a datos
- Desarrollo web
- Microservicios

---

## ¿Qué es Spring Boot?

**Spring Boot** facilita la creación de aplicaciones Spring al:
- Auto-configurar el proyecto
- No memerlukan configuración XML
- Incluir servidor embebido (Tomcat)
- Proporcionar starters (dependencias listas)
- Facilitar producción (métricas, health checks)

```
┌─────────────────────────────────────────────────────┐
│         SPRING BOOT                                 │
├─────────────────────────────────────────────────────┤
│                                                     │
│  CONVENCIÓN SOBRE CONFIGURACIÓN                     │
│  + SERVIDOR EMBEBIDO                               │
│  + STARTERS                                      │
│  + AUTO-CONFIGURACIÓN                            │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## ¿Por qué usar Spring Boot?

| Característica | Spring Tradicional | Spring Boot |
|---------------|------------------|------------|
| Configuración | Manual (XML) | Auto |
| Dependencias | Manual | Starters |
| Servidor | Externo | Embebido |
| deployment | WAR | JAR |
| Inicio | Lento | Rápido |

---

## Instalación

### Requisitos
- Java Development Kit (JDK) 17+
- Maven o Gradle
- IDE (IntelliJ IDEA recomendado)

### Instalando JDK

1. Descargar desde: https://adoptium.net/
2. Instalar y configurar JAVA_HOME
3. Verificar:
   ```bash
   java -version
   ```

### Instalando Maven

1. Descargar desde: https://maven.apache.org/
2. Agregar al PATH
3. Verificar:
   ```bash
   mvn -version
   ```

---

## Crear un proyecto

### Opción 1: Spring Initializr (https://start.spring.io/)

```
1. Ir a https://start.spring.io/
2. Seleccionar:
   - Project: Maven
   - Language: Java
   - Spring Boot: 3.x (más reciente estable)
   - Group: com.ejemplo
   - Artifact: mi-proyecto
   - Dependencies: Web (Spring Web)
3. Click "Generate"
4. Descomprimir y abrir en IDE
```

### Opción 2: Línea de comandos

```bash
curl https://start.spring.io/starter.zip \
  -d groupId=com.ejemplo \
  -d artifactId=mi-proyecto \
  -d name=MiProyecto \
  -d dependencies=web \
  -o mi-proyecto.zip

unzip mi-proyecto.zip
```

---

## Estructura del proyecto

```
mi-proyecto/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ejemplo/miproyecto/
│   │   │       └── MiProyectoApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │
│   └── test/
│       └── java/
│           └── com/ejemplo/miproyecto/
│               └── MiProyectoApplicationTests.java
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

### pom.xml (Maven)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
    </parent>
    
    <groupId>com.ejemplo</groupId>
    <artifactId>mi-proyecto</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    
    <properties>
        <java.version>17</java.version>
    </properties>
    
    <dependencies>
        <!-- Spring Web -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
    </dependencies>
    
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

---

## Annotations básicas

### @SpringBootApplication

```java
@SpringBootApplication
public class MiProyectoApplication {
    public static void main(String[] args) {
        SpringApplication.run(MiProyectoApplication.class, args);
    }
}
```

Combina:
- @Configuration
- @EnableAutoConfiguration
- @ComponentScan

### @RestController

```java
@RestController
public class HolaController {
    
    @GetMapping("/hola")
    public String hola() {
        return "¡Hola Mundo!";
    }
}
```

### @GetMapping, @PostMapping, @PutMapping, @DeleteMapping

```java
@GetMapping("/api/usuarios")
@PostMapping("/api/usuarios")
@PutMapping("/api/usuarios/{id}")
@DeleteMapping("/api/usuarios/{id}")
```

### @RequestMapping

```java
@RequestMapping("/api")
public class UsuarioController {
    // Rutas base para el controlador
}
```

### @RequestParam, @PathVariable, @RequestBody

```java
@GetMapping("/buscar")
public Usuario buscar(@RequestParam String nombre) {
    // ?nombre=Juan
}

@GetMapping("/usuario/{id}")
public Usuario usuario(@PathVariable Long id) {
    // /usuario/1
}

@PostMapping("/usuario")
public Usuario crear(@RequestBody Usuario usuario) {
    // JSON en el body
}
```

---

## Tu primera aplicación

### MiProyectoApplication.java

```java
package com.ejemplo.miproyecto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiProyectoApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(MiProyectoApplication.class, args);
    }
}
```

### HolaController.java

```java
package com.ejemplo.miproyecto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {
    
    @GetMapping("/")
    public String inicio() {
        return "¡Bienvenido a mi aplicación Spring Boot!";
    }
    
    @GetMapping("/saludo")
    public String saludar() {
        return "¡Hola desde Spring Boot!";
    }
    
    @GetMapping("/json")
    public Respuesta json() {
        return new Respuesta("Éxito", "Mensaje de ejemplo");
    }
}

// Clase auxiliar
class Respuesta {
    private String estado;
    private String mensaje;
    
    public Respuesta(String estado, String mensaje) {
        this.estado = estado;
        this.mensaje = mensaje;
    }
    
    // Getters
    public String getEstado() { return estado; }
    public String getMensaje() { return mensaje; }
}
```

### application.properties

```properties
# Puerto del servidor
server.port=8080

# Nombre de la aplicación
spring.application.name=mi-proyecto

# Logging
logging.level.org.springframework=INFO
```

---

## Ejecutar la aplicación

### Desde IDE (IntelliJ)

1. Ejecutar `MiProyectoApplication`
2. Abrir http://localhost:8080

### Desde línea de comandos

```bash
./mvnw spring-boot:run
```

### Compilar y ejecutar

```bash
./mvnw clean package
java -jar target/mi-proyecto.jar
```

---

## Próximos pasos

En los siguientes temas aprenderás:
- Spring Web con Thymeleaf
- Spring Data JPA con base de datos
- Crear APIs REST
- Seguridad con Spring Security

---

## Resumen

- **Spring Boot**: Framework para crear aplicaciones Spring fácilmente
- **Auto-configuración**: No necesita configuración manual
- **Servidor embebido**: Incluye Tomcat
- **Starters**: Dependencias pre-configuradas
- **Annotations**: @SpringBootApplication, @RestController, @GetMapping

---

## Siguiente Tema

Continúa con **[Spring Boot Web - Thymeleaf](../02-springboot-web/README.md)**.