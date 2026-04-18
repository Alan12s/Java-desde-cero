# Spring Data JPA - Bases de Datos

## Índice
1. [¿Qué es JPA y Hibernate?](#qué-es-jpa-y-hibernate)
2. [Configuración de base de datos](#configuración-de-base-de-datos)
3. [Entidades](#entidades)
4. [Repositories](#repositories)
5. [CRUD básico](#crud-básico)
6. [Consultas](#consultas)
7. [Transacciones](#transacciones)
8. [Ejemplo completo](#ejemplo-completo)

---

## ¿Qué es JPA y Hibernate?

### JPA (Java Persistence API)
- Especificación para mapear objetos a bases de datos relacionales (ORM)
- Define cómo los objetos Java se guardan en la base de datos

### Hibernate
- Implementación más popular de JPA
- Desarrollado por Red Hat
- Incluye utilidades adicionales

```
┌─────────────────────────────────────────────────────┐
│           ORM CON JPA/HIBERNATE                      │
├─────────────────────────────────────────────────────┤
│                                                     │
│   JAVA          ↔        BASE DE DATOS              │
│                                                     │
│   Clase    ────────────►    Tabla                 │
│   Objeto   ────────────►    Fila                 │
│   Atributo ────────────►    Columna             │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Configuración de base de datos

### Dependencias Maven

```xml
<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- MySQL -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- H2 (para desarrollo) -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

### application.properties

```properties
# Configuración MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/mibasedatos
spring.datasource.username=root
spring.datasource.password=contraseña
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### Configuración H2 (desarrollo)

```properties
# H2 en memoria
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 en archivo
spring.datasource.url=jdbc:h2:file:./data/testdb
```

---

## Entidades

### @Entity y @Table

```java
@Entity
@Table(name = "usuarios")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @Column(unique = true)
    private String email;
    
    private boolean activo;
    
    // Constructores, getters, setters
}
```

### @Id y @GeneratedValue

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;  // AUTO_INCREMENT

@GeneratedValue(strategy = GenerationType.SEQUENCE)
private Long id;  // Secuencia de base de datos

@GeneratedValue(strategy = GenerationType.AUTO)
private Long id;  // Hibernate decide
```

### @Column

```java
@Column(
    name = "nombre_usuario",
    nullable = false,
    length = 100,
    unique = true
)
private String nombre;
```

### @Transient (no guardar)

```java
@Transient
private String temporal;
```

### @Temporal (fechas)

```java
@Temporal(TemporalType.DATE)
private Date fechaNacimiento;

@Temporal(TemporalType.TIMESTAMP)
private Date fechaCreacion;
```

---

## Repositories

### CrudRepository

```java
public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
    // Métodos heredados:
    // - save(entity)
    // - findById(id)
    // - existsById(id)
    // - findAll()
    // - count()
    // - delete(entity)
    // - deleteById(id)
}
```

### JpaRepository

```java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Métodos adicionales:
    // - saveAndFlush(entity)
    // - deleteInBatch(entities)
    // - findAll()
    // - flush()
}
```

### PagingAndSortingRepository

```java
public interface UsuarioRepository extends 
        PagingAndSortingRepository<Usuario, Long> {
    // Métodos adicionales:
    // - findAll(Sort)
    // - findAll(Pageable)
}
```

---

## CRUD básico

### Servicio

```java
@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    // Create
    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
    
    // Read
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }
    
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    // Update
    public Usuario actualizar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
    
    // Delete
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
```

### Controlador

```java
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listarTodos();
    }
    
    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return usuarioService.guardar(usuario);
    }
}
```

---

## Consultas

### Derived Query Methods

```java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Buscar por email
    Optional<Usuario> findByEmail(String email);
    
    // Buscar por nombre mengandung
    List<Usuario> findByNombreContaining(String nombre);
    
    // Buscar por activo
    List<Usuario> findByActivoTrue();
    
    // Contar
    long countByActivoTrue();
    
    // Eliminar por email
    void deleteByEmail(String email);
}
```

### @Query (JPQL)

```java
@Query("SELECT u FROM Usuario u WHERE u.email = ?1")
Optional<Usuario> buscarPorEmail(String email);

@Query("SELECT u FROM Usuario u WHERE u.nombre LIKE %:nombre%")
List<Usuario> buscarPorNombre(String nombre);

@Query("SELECT u FROM Usuario u WHERE u.activo = true")
List<Usuario> buscarActivos();
```

### @Query con SQL nativo

```java
@Query(value = "SELECT * FROM usuarios", nativeQuery = true)
List<Usuario> buscarTodos();
```

---

## Transacciones

### @Transactional

```java
@Service
@Transactional
public class UsuarioService {
    
    @Transactional(readOnly = true)
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    public void guardarMultiple(List<Usuario> usuarios) {
        usuarioRepository.saveAll(usuarios);
    }
}
```

### Rollback y Commit

```java
@Transactional(rollbackFor = Exception.class)
public void operar() {
    // Si hay excepción, hace rollback
    // Si no hay excepción, hace commit
}
```

---

## Ejemplo completo

### Entidad

```java
@Entity
public class Producto {
    
    @Id
    @GeneratedValue
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    private String descripcion;
    
    private double precio;
    
    private int stock;
    
    @ManyToOne
    private Categoria categoria;
    
    // Getters y setters
}
```

### Repository

```java
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    List<Producto> findByNombreContaining(String nombre);
    
    List<Producto> findByPrecioLessThanEqual(double precio);
    
    @Query("SELECT p FROM Producto p WHERE p.stock < 10")
    List<Producto> findProductosConBajoStock();
}
```

### Servicio

```java
@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    
    @Transactional
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }
    
    @Transactional(readOnly = true)
    public List<Producto> listar() {
        return productoRepository.findAll();
    }
}
```

### Controlador REST

```java
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/productos")
public class ProductoController {
    
    private final ProductoService productoService;
    
    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.listar());
    }
}
```

---

## Resumen

- **JPA**: Especificación ORM para Java
- **Hibernate**: Implementación más popular de JPA
- **@Entity**: Mapear clase a tabla
- **Repository**: Acceso a datos
- **@Transactional**: Manejo de transacciones

---

## Siguiente Tema

Continúa con **[REST API](../04-springboot-rest-api/README.md)**.