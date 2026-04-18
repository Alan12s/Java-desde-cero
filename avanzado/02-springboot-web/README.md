# Spring Boot Web con Thymeleaf

## Índice
1. [¿Qué es Thymeleaf?](#qué-es-thymeleaf)
2. [Configuración](#configuración)
3. [Controladores](#controladores)
4. [Plantillas HTML](#plantillas-html)
5. [Pasar datos a la vista](#pasar-datos-a-la-vista)
6. [Formularios](#formularios)
7. [Ejemplo completo](#ejemplo-completo)

---

## ¿Qué es Thymeleaf?

**Thymeleaf** es un motor de plantillas para Java que permite crear páginas HTML dinámicas. Funciona en el servidor y genera HTML estático para el navegador.

```
┌─────────────────────────────────────────────────────┐
│              THYMELEAF                             │
├─────────────────────────────────────────────────────┤
│                                                     │
│  PLANTILLA HTML + DATOS                              │
│          ↓                                          │
│  HTML DINÁMICO                                     │
│          ↓                                          │
│  NAVEGADOR                                         │
│                                                     │
└─────────────────────────────────────────────────────┘
```

### Dependencias Maven

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
```

---

## Configuración

### application.properties

```properties
# Configuración de Thymeleaf
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.mode=HTML
spring.thymeleaf.encoding=UTF-8
```

### Estructura de carpetas

```
src/main/resources/
├── templates/
│   ├── index.html
│   ├── usuario/
│   │   └── lista.html
│   └── errores/
│       └── 404.html
│
└── static/
    ├── css/
    └── js/
```

---

## Controladores

###@Controller (para vistas)

```java
@Controller
public class UsuarioController {
    
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = Arrays.asList(
            new Usuario("Juan", "juan@email.com"),
            new María("email.com")
        );
        
        model.addAttribute("usuarios", usuarios);
        
        return "usuarios/lista";  // templates/usuarios/lista.html
    }
}
```

### Model y ModelMap

```java
@GetMapping("/ejemplo")
public String ejemplo(Model model) {
    // Agregar atributos
    model.addAttribute("mensaje", "Hola Mundo");
    model.addAttribute("numero", 42);
    
    return "vista";  // -> templates/vista.html
}
```

---

## Plantillas HTML

### Estructura básica

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Título</title>
</head>
<body>
    <!-- Contenido -->
</body>
</html>
```

### th:text (mostrar texto)

```html
<!-- Mostrar variable -->
<p th:text="${mensaje}">Texto por defecto</p>

<!-- Mostrar propiedad de objeto -->
<p th:text="${usuario.nombre}">Nombre</p>
```

### th:each (iterar)

```html
<!-- Iterar sobre lista -->
<ul>
    <li th:each="usuario : ${usuarios}">
        <span th:text="${usuario.nombre}">Nombre</span>
    </li>
</ul>
```

### th:if / th:unless (condicionales)

```html
<div th:if="${usuario.activo}">
    Usuario activo
</div>

<div th:unless="${usuario.activo}">
    Usuario inactivo
</div>
```

---

## Pasar datos a la vista

### Desde el controlador

```java
@Controller
public class InicioController {
    
    @GetMapping("/")
    public String inicio(Model model) {
        // String
        model.addAttribute("mensaje", "Bienvenido");
        
        // Objeto
        model.addAttribute("usuario", new Usuario("Juan", "juan@email.com"));
        
        // Lista
        model.addAttribute("usuarios", getUsuarios());
        
        // Objeto con atributos anidados
        model.addAttribute("configuracion", configuracion);
        
        return "index";
    }
}
```

### En la plantilla

```html
<!-- Simple -->
<p th:text="${mensaje}"></p>

<!-- Objeto -->
<p th:text="${usuario.nombre}"></p>
<p th:text="${usuario.email}"></p>

<!--Condición -->
<p th:if="${usuarios.size() > 0}">
    Hay usuarios registrados
</p>
```

---

## Formularios

### Form con Thymeleaf

```html
<form th:action="@{/guardar}" th:object="${usuario}" method="post">
    
    <!-- Campo de texto -->
    <input type="text" th:field="*{nombre}" />
    
    <!-- Campo de email -->
    <input type="email" th:field="*{email}" />
    
    <!-- Botón enviar -->
    <button type="submit">Guardar</button>
</form>
```

### Controlador para formulario

```java
@PostMapping("/guardar")
public String guardar(@ModelAttribute Usuario usuario, Model model) {
    // Guardar usuario
    usuarioService.guardar(usuario);
    
    // Redireccionar
    return "redirect:/usuarios";
}
```

---

## Ejemplo completo

### Usuario.java (Entidad)

```java
public class Usuario {
    private Long id;
    private String nombre;
    private String email;
    private boolean activo;
    
    // Constructores, getters, setters
}
```

### UsuarioController.java

```java
@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "usuarios/lista";
    }
    
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuarios/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }
}
```

### templates/usuarios/lista.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Lista de Usuarios</title>
</head>
<body>
    <h1>Lista de Usuarios</h1>
    
    <a th:href="@{/usuarios/nuevo}">Nuevo Usuario</a>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Email</th>
                <th>Activo</th>
            </tr>
        </thead>
        <tbody>
            <tr th:each="usuario : ${usuarios}">
                <td th:text="${usuario.id}">1</td>
                <td th:text="${usuario.nombre}">Juan</td>
                <td th:text="${usuario.email}">juan@email.com</td>
                <td th:text="${usuario.activo} ? 'Sí' : 'No'">Sí</td>
            </tr>
        </tbody>
    </table>
</body>
</html>
```

### templates/usuarios/formulario.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Formulario de Usuario</title>
</head>
<body>
    <h1 th:text="${usuario.id == null ? 'Nuevo Usuario' : 'Editar Usuario'}">
        Usuario
    </h1>
    
    <form th:action="@{/usuarios/guardar}" 
          th:object="${usuario}" 
          method="post">
        
        <input type="hidden" th:field="*{id}" />
        
        <label>Nombre:</label>
        <input type="text" th:field="*{nombre}" />
        
        <label>Email:</label>
        <input type="email" th:field="*{email}" />
        
        <label>
            <input type="checkbox" th:field="*{activo}" />
            Activo
        </label>
        
        <button type="submit">Guardar</button>
    </form>
    
    <a th:href="@{/usuarios}">Volver</a>
</body>
</html>
```

---

## Resumen

- **Thymeleaf**: Motor de plantillas HTML para Spring Boot
- **th:text**: Mostrar texto
- **th:each**: Iterar listas
- **th:if**: Condicionales
- **th:form**: Formularios con binding

---

## Siguiente Tema

Continúa con **[Spring Data JPA - Bases de Datos](../03-springboot-data-jpa/README.md)**.