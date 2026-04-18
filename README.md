# Curso Completo de Java - Desde Cero hasta Avanzado

## Índice
1. [Descripción del Curso](#descripción-del-curso)
2. [Estructura del Curso](#estructura-del-curso)
3. [Nivel Básico](#nivel-básico)
4. [Nivel Intermedio](#nivel-intermedio)
5. [Nivel Avanzado](#nivel-avanzado)
6. [Proyectos](#proyectos)
7. [Tecnologías y Herramientas](#tecnologías-y-herramientas)
8. [Cómo Usar Este Curso](#cómo-usar-este-curso)
9. [Requisitos Previos](#requisitos-previos)
10. [Bibliografía Recomendada](#bibliografía-recomendada)

---

## Descripción del Curso

Este curso está diseñado para enseñarte Java desde cero, sin conocimientos previos necessários. Java es un lenguaje de programación orientado a objetos, creado por Sun Microsystems en 1995, y actualmente propiedad de Oracle. Es uno de los lenguajes más populares del mundo, utilizado en:
- Aplicaciones empresariales y de escritorio
- Desarrollo web (especialmente con Spring Boot)
- Aplicaciones Android
- Sistemas distribuidos
- Big Data y ciencia de datos

El curso está dividido en tres niveles progresivos:
- **Básico**: Fundamentos del lenguaje, variables, tipos de datos, control de flujo
- **Intermedio**: Programación Orientada a Objetos (POO), colecciones, manejo de archivos, excepciones
- **Avanzado**: Spring Boot, bases de datos, REST API, seguridad

---

## Estructura del Curso

```
java-curso/
├── basico/                    # Nivel Básico
│   ├── 01-variables-tipos/   # Variables y tipos de datos primitivos
│   ├── 02-operadores/        # Operadores aritméticos, lógicos y de comparación
│   ├── 03-condicionales/     # Sentencias if-else, switch
│   ├── 04-ciclos/            # Bucles for, while, do-while
│   ├── 05-funciones/        # Métodos y funciones
│   ├── 06-ejercicios/        # Ejercicios de práctica
│   └── 07-proyecto-pequeno/  # Proyecto pequeño (calculadora)
│
├── intermedio/                # Nivel Intermedio
│   ├── 01-poo-clases-objetos/ # Clases, objetos y encapsulamiento
│   ├── 02-herencia-polimorfismo/ # Herencia y polimorfismo
│   ├── 03-excepciones/       # Manejo de excepciones
│   ├── 04-colecciones/       # Listas, conjuntos, mapas
│   ├── 05-archivos/          # Lectura y escritura de archivos
│   ├── 06-interfaces-abstractas/ # Interfaces y clases abstractas
│   ├── 07-ejercicios/        # Ejercicios de práctica
│   └── 08-proyecto-mediano/  # Proyecto mediano (gestión de biblioteca)
│
├── avanzado/                  # Nivel Avanzado
│   ├── 01-springboot-intro/ # Introducción a Spring Boot
│   ├── 02-springboot-web/   # Spring Boot Web (Thymeleaf)
│   ├── 03-springboot-data-jpa/ # JPA y Hibernate
│   ├── 04-springboot-rest-api/ # Crear APIs REST
│   ├── 05-springboot-security/ # Seguridad con Spring Security
│   └── 06-proyecto-grande/  # Proyecto grande (API REST completa)
│
├── proyectos/                # Proyectos finales
│   ├── web/                 # Proyecto web con Spring Boot
│   ├── escritorio/          # Proyecto escritorio con JavaFX
│   └── consola/             # Proyecto de consola
│
└── intro/                    # Introducciones adicionales
    ├── springboot/          # Introducción a Spring Boot
    ├── escritorio-java/     # Apps de escritorio en Java
    └── bases-datos/         # Bases de datos compatibles
```

---

## Nivel Básico

El nivel básico te enseñará los fundamentos del lenguaje Java. No necesitas ningún conocimiento previo de programación.

### Temas Cubiertos

#### 1. Variables y Tipos de Datos (01-variables-tipos/)
- **Variables**: Contenedores para almacenar datos. Una variable tiene:
  - Nombre (identificador)
  - Tipo de dato
  - Valor
- **Tipos de datos primitivos**:
  - `int`: Números enteros (-2,147,483,648 a 2,147,483,647)
  - `long`: Números enteros grandes
  - `double`: Números decimales (precision doble)
  - `float`: Números decimales (precision simple)
  - `boolean`: Valores true/false
  - `char`: Un solo carácter ('A', 'b', '1')
  - `byte`: Números pequeños (-128 a 127)
  - `short`: Números pequeños (-32,768 a 32,767)
- **Tipos de referencia**: Strings, arrays, objetos

#### 2. Operadores (02-operadores/)
- **Aritméticos**: `+`, `-`, `*`, `/`, `%`
- **Comparación**: `==`, `!=`, `>`, `<`, `>=`, `<=`
- **Lógicos**: `&&` (AND), `||` (OR), `!` (NOT)
- **Incremento/Decremento**: `++`, `--`
- **Asignación**: `=`, `+=`, `-=`, `*=`, `/=`

#### 3. Condicionales (03-condicionales/)
- **Sentencia if-else**: Ejecutar código basándose en condiciones
- **Sentencia switch**: Múltiples casos de decisión
- **Operador ternario**: Forma corta de if-else

#### 4. Ciclos (04-ciclos/)
- **for**: Ciclos con contador conocido
- **while**: Ciclos con condición al inicio
- **do-while**: Ciclos con condición al final (ejecuta al menos una vez)
- **break y continue**: Controlar el flujo del ciclo

#### 5. Funciones (05-funciones/)
- **Métodos**: Bloques de código reutilizables
- **Parámetros y argumentos**: Datos de entrada
- **Valores de retorno**: Datos de salida
- **Sobrecarga de métodos**: Múltiples métodos con el mismo nombre

#### 6. Ejercicios (06-ejercicios/)
Ejercicios prácticos para reforzar cada tema.

#### 7. Proyecto Pequeño (07-proyecto-pequeno/)
**Calculadora en consola** - Aplica todos los conceptos aprendidos.

---

## Nivel Intermedio

El nivel intermedio te enseña conceptos más avanzados de Java, incluyendo Programación Orientada a Objetos.

### Temas Cubiertos

#### 1. POO - Clases y Objetos (01-poo-clases-objetos/)
- **Clase**: Planilla o molde para crear objetos
- **Objeto**: Instancia de una clase
- **Encapsulamiento**: Proteger datos con modificadores de acceso
  - `public`: Accesible desde cualquier lugar
  - `private`: Solo accesible dentro de la clase
  - `protected`: Accesible dentro del paquete y subclases
  - (sin modificador): Package-private
- **Constructores**: Métodos especiales para crear objetos
- **Getters y Setters**: Métodos para acceder y modificar datos privados

#### 2. Herencia y Polimorfismo (02-herencia-polimorfismo/)
- **Herencia**: Mecanismo por el cual una clase hereda propiedades de otra
- **Clase padre (superclase)**: Clase de la cual se hereda
- **Clase hija (subclase)**: Clase que hereda
- **Sobreescritura de métodos**: Redefinir métodos de la clase padre
- **Polimorfismo**: Capacidad de un objeto de tomar muchas formas
- **Palabra clave extends**: Para heredar de una clase
- **Palabra clave super**: Para acceder a la clase padre

#### 3. Excepciones (03-excepciones/)
- **Exception**: Evento que interrumpe el flujo normal del programa
- **Tipos de excepciones**:
  - Checked (verificadas): Deben ser manejadas o declaradas
  - Unchecked (no verificadas): Errores de programación
- **Bloque try-catch**: Manejar excepciones
- **Bloque finally**: Código que siempre se ejecuta
- **throw**: Lanzar una excepción
- **throws**: Declarar excepciones en la firma del método

#### 4. Colecciones (04-colecciones/)
- **List**: Colección ordenada que permite duplicados
  - `ArrayList`: Implementación con arrays dinámicos
  - `LinkedList`: Implementación con nodos enlazados
- **Set**: Colección sin duplicados
  - `HashSet`: Implementación con tabla hash
  - `TreeSet`: Implementación con árboles balanceados
- **Map**: Pares clave-valor
  - `HashMap`: Implementación con tabla hash
  - `TreeMap`: Implementación con árboles
- **Queue**: Colas (FIFO - First In, First Out)
- **Deque**: Colas doblemente enlazadas

#### 5. Archivos (05-archivos/)
- **File**: Representar archivos y directorios
- **FileReader/FileWriter**: Lectura/escritura de texto
- **BufferedReader/BufferedWriter**: Lectura/escritura eficiente
- **Scanner**: Leer entrada del usuario
- **FileInputStream/FileOutputStream**: Bytes
- **ObjectInputStream/ObjectOutputStream**: Objetos serializados

#### 6. Interfaces y Clases Abstractas (06-interfaces-abstractas/)
- **Interfaz**: Contrato que define métodos (sin implementación)
- **Clase abstracta**: Clase que no puede ser instanciada
- **Diferencia entre interfaz y clase abstracta**
- **Implementar múltiples interfaces**
- **Herencia única de clases**

#### 7. Ejercicios (07-ejercicios/)
Ejercicios prácticos de POO.

#### 8. Proyecto Mediano (08-proyecto-mediano/)
**Sistema de Gestión de Biblioteca** - Aplicación de consola que gestiona libros y préstamos.

---

## Nivel Avanzado

El nivel avanzado te enseña Spring Boot, el framework más popular para desarrollo web en Java.

### Temas Cubiertos

#### 1. Introducción a Spring Boot (01-springboot-intro/)
- **Spring Framework**: Framework para desarrollo Java empresarial
- **Spring Boot**: Simplificación de Spring (convención sobre configuración)
- **Ventajas de Spring Boot**:
  - Configuración automática
  - Servidor embebido (Tomcat incluido)
  - Inyección de dependencias
  - Gran ecosistema de librerías
- **Annotations (@)**: Metadatos en el código
- **Starter dependencies**: Dependencias pre-configuradas

#### 2. Spring Boot Web (02-springboot-web/)
- **Thymeleaf**: Motor de plantillas HTML
- **Controladores (@Controller, @RestController)**
- **Rutas (@RequestMapping, @GetMapping, @PostMapping)**
- **Parámetros de solicitud (@RequestParam, @PathVariable)**
- **Model**: Pasar datos a las vistas
- **Vistas**: Archivos HTML con Thymeleaf

#### 3. Spring Data JPA (03-springboot-data-jpa/)
- **JPA (Java Persistence API)**: Specificación para ORM
- **Hibernate**: Implementación más popular de JPA
- **Entidades**: Clases que se mapean a tablas de base de datos
- **Repositories**: Interfaces para acceso a datos
- **CRUD Repository**: Métodos predefinidos
- **Query Methods**: Métodos de consulta personalizados
- **@Transactional**: Manejo de transacciones

#### 4. REST API (04-springboot-rest-api/)
- **REST**: Estilo arquitectónico para servicios web
- **HTTP Methods**:
  - GET: Obtener recursos
  - POST: Crear recursos
  - PUT: Actualizar recursos
  - DELETE: Eliminar recursos
- **Status Codes**:
  - 200 OK
  - 201 Created
  - 204 No Content
  - 400 Bad Request
  - 404 Not Found
  - 500 Internal Server Error
- **JSON**: Formato de intercambio de datos
- **@ResponseBody**: Responder en formato JSON
- **@RequestBody**: Recibir datos JSON

#### 5. Spring Security (05-springboot-security/)
- **Seguridad**: Autenticación y autorización
- **Spring Security**: Framework de seguridad
- **Usuario y contraseña**: Configuración básica
- **Roles**: ADMIN, USER, etc.
- **@PreAuthorize**: Restringir acceso por rol
- **JWT**: JSON Web Tokens para APIs stateless
- **Encriptación de contraseñas**: BCrypt

#### 6. Proyecto Grande (06-proyecto-grande/)
**API REST Completa** - Sistema de gestión con:
- CRUD completo de entidades
- Spring Data JPA con base de datos
- Seguridad con roles
- Documentación con Swagger

---

## Proyectos

### Proyecto Pequeño: Calculadora (Consola)
- Nivel: Básico
- Descripción: Calculadora que realiza operaciones aritméticas básicas
- Funcionalidades:
  - Suma, resta, multiplicación, división
  - Interfaz de consola interactiva
  - Manejo de errores básicos

### Proyecto Mediano: Sistema de Biblioteca (Consola)
- Nivel: Intermedio
- Descripción: Gestión de biblioteca con libros y préstamos
- Funcionalidades:
  - Agregar, listar, buscar, eliminar libros
  - Registrar préstamos y devoluciones
  - Persistencia en archivos de texto
  - Menú interactivo

### Proyecto Grande: API REST (Web)
- Nivel: Avanzado
- Descripción: API completa con Spring Boot
- Funcionalidades:
  - CRUD de entidades (usuarios, productos, pedidos)
  - Base de datos MySQL/PostgreSQL
  - Seguridad con JWT
  - Documentación Swagger
  - Tests unitarios

### Proyectos Adicionales

#### Proyecto Web: Aplicación Web con Thymeleaf
- Tecnologías: Spring Boot, Thymeleaf, Bootstrap, MySQL
- Descripción: Aplicación web completa con interfaz de usuario

#### Proyecto Escritorio: Aplicación JavaFX
- Tecnologías: JavaFX, Scene Builder, SQLite
- Descripción: Aplicación de escritorio con GUI moderna

---

## Tecnologías y Herramientas

### Java
- **Java SE (Standard Edition)**: Java básico para aplicaciones de escritorio y consola
- **Java EE (Enterprise Edition)**: Ahora Jakarta EE - para aplicaciones empresariales
- **Versión recomendada**: Java 17 (LTS) o Java 21 (LTS)

### Frameworks y Librerías
- **Spring Boot 3.x**: Framework principal
- **Hibernate/JPA**: ORM para bases de datos
- **Spring Security**: Seguridad
- **Lombok**:减少 código boilerplate
- **Jackson**: Procesamiento JSON

### Bases de Datos Soportadas
- **MySQL**: Base de datos relacional popular
- **PostgreSQL**: Base de datos relacional avanzada
- **SQLite**: Base de datos embebida, simple
- **H2**: Base de datos en memoria para desarrollo
- **MongoDB**: Base de datos NoSQL (con Spring Data MongoDB)

### Herramientas de Desarrollo
- **IDE**: IntelliJ IDEA (recomendado), Eclipse, VS Code
- **Build Tool**: Maven o Gradle
- **Version Control**: Git

---

## Cómo Usar Este Curso

### Secuencia Recomendada

1. **Nivel Básico** (2-3 semanas)
   - Lee cada tema teórico
   - Ejecuta los ejemplos en tu IDE
   - Realiza los ejercicios propuestos
   - Completa el proyecto pequeño

2. **Nivel Intermedio** (3-4 semanas)
   - Entiende los conceptos de POO profundamente
   - Practica con las colecciones
   - Maneja archivos y excepciones
   - Completa el proyecto mediano

3. **Nivel Avanzado** (4-6 semanas)
   - Aprende Spring Boot con práctica
   - Integra una base de datos
   - Crea tu primera API REST
   - Completa el proyecto grande

### Cómo Ejecutar los Ejemplos

1. **Usando javac y java (línea de comandos)**:
   ```bash
   javac MiArchivo.java
   java MiArchivo
   ```

2. **Usando un IDE (IntelliJ IDEA)**:
   - Crear nuevo proyecto Java
   - Copiar el código en un archivo .java
   - Ejecutar con Shift+F10

3. **Usando Maven**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

---

## Requisitos Previos

### Software Necesario
- **Java Development Kit (JDK) 17+**: Descargar de oracle.com o adoptium.net
- **Un IDE**: IntelliJ IDEA Community (gratuito) o Eclipse
- **Base de datos** (para nivel avanzado):
  - MySQL (mysql.com)
  - PostgreSQL (postgresql.org)
  - O usar H2 (incluido en Spring Boot)

### Conocimientos Recomendados
- Ninguno prévio necessário - este curso empieza desde cero
- Básicos de использование de ordenador
- Ganas de aprender y practicar

---

## Bibliografía Recomendada

### Libros
1. **"Thinking in Java"** - Bruce Eckel (Español disponible)
2. **"Effective Java"** - Joshua Bloch (Avanzado)
3. **"Head First Java"** - Kathy Sierra (Principiante)

### Recursos Online
1. **Documentación oficial de Java**: docs.oracle.com/javase/
2. **Spring Boot Guides**: spring.io/guides
3. **Baeldung**: baeldung.com (Excelente documentación en inglés)

---

## Licencia

Este curso es de uso educativo gratuito.

---

## Contribuciones

Si deseas contribuir a mejorar este curso, por favor contacta al autor.

---

**Fecha de creación**: Abril 2026
**Última actualización**: Abril 2026
**Versión**: 1.0