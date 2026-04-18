# Introducción a Spring Boot

## ¿Qué es Spring Boot?

**Spring Boot** es un framework que facilita la creación de aplicaciones empresariales en Java. Fue creado para simplificar la configuración y el despliegue de aplicaciones Spring.

### Principales características

1. **Auto-configuración**: Spring Boot configura automáticamente los componentes necesarios
2. **Servidor embebido**: No necesitas instalar Tomcat, ya viene incluido
3. **Starter dependencies**: Solo agregas dependencias y listo
4. **Convención sobre configuración**: opinionated, menos decisiones que tomar

### ¿Para qué sirve Spring Boot?

Spring Boot se usa principalmente para crear:

- **APIs REST**: Servicios web que exponen endpoints
- **Aplicaciones Web**: Con Thymeleaf o cualquier frontend
- **Microservicios**: Servicios pequeños y autónomos
- **Aplicaciones empresariales**: Sistemas de gestión

### Ejemplo rápido

```java
@SpringBootApplication
public class MiAplicacion {
    public static void main(String[] args) {
        SpringApplication.run(MiAplicacion.class, args);
    }
}

@RestController
class HolaController {
    @GetMapping("/hola")
    public String hola() {
        return "¡Hola desde Spring Boot!";
    }
}
```

Al ejecutar, tenemos un servidor funcionando en http://localhost:8080

### ¿Por qué aprender Spring Boot?

| Ventaja | Descripción |
|---------|-----------|
| Popularidad | Mucho demanda en el mercado |
| Ecosistema | Integración con bases de datos, seguridad, etc. |
| Productividad | Menos código boilerplate |
| Comunidad | Excelente documentación |

### Siguientes pasos en el curso

1. Spring Boot Web (Thymeleaf)
2. Spring Data JPA (bases de datos)
3. REST API
4. Spring Security

---

## Recursos adicionales

- Documentación oficial: https://spring.io/projects/spring-boot
- Guías: https://spring.io/guides
- Baeldung: https://www.baeldung.com/spring-boot