# Proyecto Grande: API REST Completa

## Índice
1. [Descripción del Proyecto](#descripción-del-proyecto)
2. [Arquitectura](#arquitectura)
3. [Tecnologías](#tecnologías)
4. [Estructura del Proyecto](#estructura-del-proyecto)
5. [Código Fuente](#código-fuente)
6. [Cómo Ejecutar](#cómo-ejecutar)
7. [Endpoints](#endpoints)
8. [Pruebas](#pruebas)

---

## Descripción del Proyecto

El **Proyecto Grande** es una API REST completa para gestión de productos y pedidos, con:
- CRUD completo de entidades
- Base de datos MySQL/PostgreSQL
- Seguridad con JWT
- Documentación Swagger
- Tests unitarios

### Funcionalidades

1. **Gestión de Usuarios**: Registro, login, roles
2. **Gestión de Productos**: CRUD completo
3. **Gestión de Pedidos**: Crear pedidos, listar por usuario
4. **Seguridad**: Autenticación JWT, roles (USER, ADMIN)

---

## Arquitectura

```
┌─────────────────────────────────────────────────────┐
│           ARQUITECTURA DEL PROYECTO                 │
├─────────────────────────────────────────────────────┤
│                                                     │
│  CLIENTE (Postman/Browser)                         │
│         ↓                                          │
│  CONTROLLER (API REST)                             │
│         ↓                                          │
│  SERVICE (Lógica de negocio)                      │
│         ↓                                          │
│  REPOSITORY (Base de datos)                       │
│         ↓                                          │
│  BASE DE DATOS (MySQL)                           │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Tecnologías

- **Framework**: Spring Boot 3.x
- **Build**: Maven
- **Base de datos**: MySQL o PostgreSQL
- **Seguridad**: Spring Security + JWT
- **Documentación**: SpringDoc OpenAPI (Swagger)
- **Pruebas**: JUnit 5, MockMvc

---

## Estructura del Proyecto

```
src/main/java/com/proyecto/
├── ProyectoApplication.java
├── config/
│   ├── SecurityConfig.java
│   └── SwaggerConfig.java
├── controller/
│   ├── AuthController.java
│   ├── ProductoController.java
│   └── PedidoController.java
├── dto/
│   ├── LoginRequest.java
│   ├── ProductoDTO.java
│   └── PedidoDTO.java
├── entity/
│   ├── Usuario.java
│   ├── Producto.java
│   └── Pedido.java
├── repository/
│   ├── UsuarioRepository.java
│   ├── ProductoRepository.java
│   └── PedidoRepository.java
├── security/
│   ├── JwtUtil.java
│   └── JwtAuthenticationFilter.java
└── service/
    ├── AuthService.java
    ├── ProductoService.java
    └── PedidoService.java
```

---

## Código Fuente

### Entidades

```java
// Usuario.java
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    private String rol;
    
    // Constructores, getters, setters
}
```

```java
// Producto.java
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    private String descripcion;
    
    private double precio;
    
    private int stock;
    
    // Getters y setters
}
```

### Repositories

```java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByNombreContaining(String nombre);
}

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByUsuarioId(Long usuarioId);
}
```

### Controllers

```java
// AuthController.java
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario usuario) {
        // Registrar usuario
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // Login y generar token
    }
}
```

```java
// ProductoController.java
@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    
    @GetMapping
    public ResponseEntity<List<Producto>> listar() { ... }
    
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscar(@PathVariable Long id) { ... }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) { ... }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Producto> actualizar(...) { ... }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) { ... }
}
```

```java
// PedidoController.java
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    
    @GetMapping
    public ResponseEntity<List<Pedido>> misPedidos(Authentication auth) { ... }
    
    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido pedido) { ... }
}
```

### Security

```java
// SecurityConfig.java
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final JwtAuthenticationFilter jwtFilter;
    private final UserDetailsService userDetailsService;
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/productos/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/api/pedidos/**").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .httpBasic(withDefaults());
        
        return http.build();
    }
}
```

---

## Endpoints

### Autenticación

| Método | Endpoint | Descripción |
|-------|----------|-----------|
| POST | /api/auth/register | Registrar usuario |
| POST | /api/auth/login | Login (retorna JWT) |

### Productos

| Método | Endpoint | Descripción |
|-------|----------|-----------|
| GET | /api/productos | Listar todos |
| GET | /api/productos/{id} | Buscar por ID |
| POST | /api/productos | Crear (ADMIN) |
| PUT | /api/productos/{id} | Actualizar (ADMIN) |
| DELETE | /api/productos/{id} | Eliminar (ADMIN) |

### Pedidos

| Método | Endpoint | Descripción |
|-------|----------|-----------|
| GET | /api/pedidos | Mis pedidos |
| POST | /api/pedidos | Crear pedido |

---

## Cómo Ejecutar

### Configuración

```properties
# application.properties
server.port=8080
spring.datasource.url=jdbc:mysql://localhost:3306/proyecto
spring.datasource.username=root
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update

jwt.secret=miClaveSecreta123
jwt.expiration=86400000
```

### Iniciar

```bash
mvn spring-boot:run
```

---

## Resumen

Este proyecto integra:
- **Spring Boot**: Framework principal
- **JPA**: Acceso a base de datos
- **REST**: API completa
- **JWT**: Seguridad stateless
- **Roles**: ADMIN y USER

---

## ¡Felicitaciones!

Has completado el curso de Java desde cero hasta avanzado.