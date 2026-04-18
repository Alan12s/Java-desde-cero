# REST API con Spring Boot

## Índice
1. [¿Qué es REST?](#qué-es-rest)
2. [Recursos y Endpoints](#recursos-y-endpoints)
3. [HTTP Methods y Status Codes](#http-methods-y-status-codes)
4. [@RestController](#restcontroller)
5. [JSON con Jackson](#json-con-jackson)
6. [Ejemplo completo](#ejemplo-completo)
7. [Excepciones y manejo de errores](#excepciones-y-manejo-de-errores)

---

## ¿Qué es REST?

**REST (Representational State Transfer)** es un estilo arquitectónico para crear servicios web. Un API REST usa HTTP para realizar operaciones CRUD.

```
┌─────────────────────────────────────────────────────┐
│                 REST API                             │
├─────────────────────────────────────────────────────┤
│                                                     │
│  CLIENTE ←────────HTTP────────→ SERVIDOR              │
│                                                     │
│  GET /api/usuarios       → Obtener usuarios         │
│  POST /api/usuarios    → Crear usuario            │
│  PUT /api/usuarios/1   → Actualizar usuario      │
│  DELETE /api/usuarios/1 → Eliminar usuario       │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Recursos y Endpoints

### namingConvention

| Recurso | Endpoint | Descripción |
|--------|----------|-----------|
| Usuarios | /api/usuarios | Colección de usuarios |
| Usuario | /api/usuarios/{id} | Usuario específico |
| Productos | /api/productos | Colección de productos |

### Ejemplos

```
GET    /api/usuarios          → Listar todos
GET    /api/usuarios/1       → Obtener uno
POST   /api/usuarios        → Crear nuevo
PUT    /api/usuarios/1       → Actualizar
DELETE /api/usuarios/1       → Eliminar
```

---

## HTTP Methods y Status Codes

### Métodos HTTP

| Método | Operación | idempotente |
|--------|----------|-----------|
| GET | Leer | Sí |
| POST | Crear | No |
| PUT | Reemplazar | Sí |
| PATCH | Modificar parcialmente | No |
| DELETE | Eliminar | Sí |

### Status Codes

| Código | Significado |
|--------|-------------|
| 200 | OK |
| 201 | Created (creado) |
| 204 | No Content (sin contenido) |
| 400 | Bad Request (error del cliente) |
| 401 | Unauthorized (no autorizado) |
| 404 | Not Found (no encontrado) |
| 500 | Internal Server Error (error del servidor) |

---

## @RestController

```java
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioApiController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    // GET /api/usuarios
    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(usuarioService.listar());
    }
    
    // GET /api/usuarios/1
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable Long id) {
        return usuarioService.buscar(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    // POST /api/usuarios
    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
        Usuario nuevo = usuarioService.guardar(usuario);
        return ResponseEntity.ok(nuevo);
    }
    
    // PUT /api/usuarios/1
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(
            @PathVariable Long id,
            @RequestBody Usuario usuario) {
        return usuarioService.buscar(id)
            .map(u -> {
                u.setNombre(usuario.getNombre());
                u.setEmail(usuario.getEmail());
                return ResponseEntity.ok(usuarioService.guardar(u));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    // DELETE /api/usuarios/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (usuarioService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
```

---

## JSON con Jackson

### @RequestBody y @ResponseBody

```java
@PostMapping
public Usuario crear(@RequestBody Usuario usuario) {
    return usuarioService.guardar(usuario);
}

@PostMapping
@ResponseBody
public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
    return ResponseEntity.ok(usuarioService.guardar(usuario));
}
```

### Anotaciones Jackson

```java
public class Usuario {
    
    @Id
    @GeneratedValue
    private Long id;
    
    @Column(unique = true)
    private String email;
    
    @JsonIgnore
    private String password;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;
    
    @JsonProperty("nombreCompleto")
    private String nombre;
}
```

---

## Ejemplo completo

### Entidad

```java
@Entity
public class Tarea {
    
    @Id
    @GeneratedValue
    private Long id;
    
    @Column(nullable = false)
    private String titulo;
    
    private String descripcion;
    
    private boolean completada;
    
    // Getters y setters
}
```

### DTO

```java
public class TareaDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private boolean completada;
}
```

### Repository

```java
public interface TareaRepository extends JpaRepository<Tarea, Long> {
}
```

### Servicio

```java
@Service
@RequiredArgsConstructor
public class TareaService {
    
    private final TareaRepository tareaRepository;
    
    @Transactional(readOnly = true)
    public List<Tarea> listar() {
        return tareaRepository.findAll();
    }
    
    public Optional<Tarea> buscar(Long id) {
        return tareaRepository.findById(id);
    }
    
    @Transactional
    public Tarea guardar(Tarea tarea) {
        return tareaRepository.save(tarea);
    }
    
    @Transactional
    public boolean eliminar(Long id) {
        if (tareaRepository.existsById(id)) {
            tareaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
```

### Controller

```java
@RestController
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {
    
    private final TareaService tareaService;
    
    @GetMapping
    public ResponseEntity<List<Tarea>> listar() {
        return ResponseEntity.ok(tareaService.listar());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> buscar(@PathVariable Long id) {
        return tareaService.buscar(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Tarea> crear(@RequestBody Tarea tarea) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(tareaService.guardar(tarea));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(
            @PathVariable Long id,
            @RequestBody Tarea tarea) {
        return tareaService.buscar(id)
            .map(t -> {
                t.setTitulo(tarea.getTitulo());
                t.setDescripcion(tarea.getDescripcion());
                t.setCompletada(tarea.isCompletada());
                return ResponseEntity.ok(tareaService.guardar(t));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (tareaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
```

---

## Excepciones y manejo de errores

### @ControllerAdvice

```java
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(UsuarioNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handleNotFound(UsuarioNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse(ex.getMessage()));
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ErrorResponse("Error interno"));
    }
}
```

### ResponseEntity

```java
public ResponseEntity<Usuario> buscar(Long id) {
    return usuarioService.buscar(id)
        .map(u -> ResponseEntity.ok(u))
        .orElseGet(() -> ResponseEntity.notFound().build());
}
```

---

## Resumen

- **REST**: Estilo arquitectónico para APIs
- **Endpoints**: URLs para recursos
- **HTTP Methods**: GET, POST, PUT, DELETE
- **Status Codes**: 200, 201, 404, etc.
- **@RestController**: Crea endpoints REST

---

## Siguiente Tema

Continúa con **[Spring Security](../05-springboot-security/README.md)**.