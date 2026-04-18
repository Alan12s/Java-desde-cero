# Proyecto Mediano: Sistema de Biblioteca

## Índice
1. [Descripción del Proyecto](#descripción-del-proyecto)
2. [Requisitos](#requisitos)
3. [Diseño del Sistema](#diseño-del-sistema)
4. [Clases del Sistema](#clases-del-sistema)
5. [Código Fuente](#código-fuente)
6. [Cómo Ejecutar](#cómo-ejecutar)
7. [Mejoras](#mejoras)

---

## Descripción del Proyecto

El **Proyecto Mediano** es un Sistema de Gestión de Biblioteca que gestiona libros, préstamos y usuarios. Este proyecto aplica los conceptos del nivel intermedio:

- Programación Orientada a Objetos (POO)
- Colecciones (List, Map)
- Archivos (persistencia)
- Excepciones
- Interfaces y clases abstractas

### Funcionalidades

El sistema puede:
1. Agregar, buscar, modificar y eliminar libros
2. Registrar préstamos y devoluciones
3. Guardar y cargar datos desde archivo
4. Menú interactivo

---

## Requisitos

### Conocimientos necesarios
- Clases y objetos
- Herencia y polimorfismo
- Colecciones (ArrayList, HashMap)
- Archivos (File, FileReader, FileWriter)
- Excepciones (try-catch)
- Interfaces

### Datos del sistema
- **Libros**: título, autor, isbn, año, género, disponible
- **Préstamos**: libro, usuario, fecha_préstamo, fecha_devolución

---

## Diseño del Sistema

```
┌─────────────────────────────────────────────────────┐
│        SISTEMA DE BIBLIOTECA                        │
├─────────────────────────────────────────────────────┤
│                                                     │
│  ┌─────────────┐    ┌─────────────┐                  │
│  │   Libro    │    │  Prestamo  │                  │
│  └─────────────┘    └─────────────┘                  │
│         │                 │                         │
│  ┌─────────────┐        │                         │
│  │ Biblioteca │────────┘                         │
│  └─────────────┘                                  │
│                                                   │
└─────────────────────────────────────────────────────┘
```

---

## Clases del Sistema

### Interfaz Gestorable

```java
public interface Gestorable {
    void agregar(Object obj);
    void eliminar(Object obj);
    void buscar(String criterio);
}
```

### Clase Libro

```java
public class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private int anio;
    private String genero;
    private boolean disponible;
    
    // Constructores, getters, setters, toString
}
```

### Clase Prestamo

```java
public class Prestamo {
    private Libro libro;
    private String usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    
    // Constructores, getters, setters
}
```

### Clase Biblioteca

```java
public class Biblioteca {
    private List<Libro> libros;
    private List<Prestamo> prestamos;
    
    // Métodos CRUD libros
    // Métodos préstamos
    // Métodos persistencia
}
```

---

## Código Fuente

### Libro.java

```java
import java.util.Objects;

/**
 * Representa un libro en la biblioteca
 */
public class Libro {
    
    private String titulo;
    private String autor;
    private String isbn;
    private int anio;
    private String genero;
    private boolean disponible;
    
    // Constructor vacío
    public Libro() {
        this.disponible = true;
    }
    
    // Constructor con parámetros
    public Libro(String titulo, String autor, String isbn, 
                int anio, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anio = anio;
        this.genero = genero;
        this.disponible = true;
    }
    
    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public int getAnio() { return anio; }
    public String getGenero() { return genero; }
    public boolean isDisponible() { return disponible; }
    
    // Setters
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setAnio(int anio) { this.anio = anio; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    
    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anio=" + anio +
                ", genero='" + genero + '\'' +
                ",Disponible=" + disponible +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(isbn, libro.isbn);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}
```

### Prestamo.java

```java
import java.time.LocalDate;

/**
 * Representa un préstamo de libro
 */
public class Prestamo {
    
    private Libro libro;
    private String usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean devuelto;
    
    public Prestamo(Libro libro, String usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now();
        this.devuelto = false;
    }
    
    // Getters
    public Libro getLibro() { return libro; }
    public String getUsuario() { return usuario; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public boolean isDevuelto() { return devuelto; }
    
    // Setter
    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
    
    public void setDevuelto(boolean devuelto) {
        this.devuelto = devuelto;
    }
    
    @Override
    public String toString() {
        return "Prestamo{" +
                "libro=" + libro.getTitulo() +
                ", usuario='" + usuario + '\'' +
                ", fechaPrestamo=" + fechaPrestamo +
                ", fechaDevolucion=" + fechaDevolucion +
                ", devuelto=" + devuelto +
                '}';
    }
}
```

### Biblioteca.java

```java
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Sistema de gestión de biblioteca
 */
public class Biblioteca {
    
    private List<Libro> libros;
    private List<Prestamo> prestamos;
    private Scanner scanner;
    private String archivoLibros;
    private String archivoPrestamos;
    
    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.archivoLibros = "biblioteca_libros.txt";
        this.archivoPrestamos = "biblioteca_prestamos.txt";
    }
    
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.cargarDatos();
        biblioteca.menu();
    }
    
    /**
     * Menú principal
     */
    public void menu() {
        int opcion = 0;
        
        do {
            System.out.println("\n=================================");
            System.out.println("   BIBLIOTECA v1.0");
            System.out.println("=================================");
            System.out.println("1. Agregar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Buscar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("5. Prestar libro");
            System.out.println("6. Devolver libro");
            System.out.println("7. Ver préstamos");
            System.out.println("8. Guardar datos");
            System.out.println("9. Salir");
            System.out.println("=================================");
            System.out.print("Opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1: agregarLibro(); break;
                    case 2: listarLibros(); break;
                    case 3: buscarLibro(); break;
                    case 4: eliminarLibro(); break;
                    case 5: prestarLibro(); break;
                    case 6: devolverLibro(); break;
                    case 7: verPrestamos(); break;
                    case 8: guardarDatos(); break;
                    case 9: System.out.println("¡Hasta luego!"); break;
                    default: System.out.println("Opción inválida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                scanner.nextLine();
            }
        } while (opcion != 9);
    }
    
    /**
     * Agregar un nuevo libro
     */
    public void agregarLibro() {
        System.out.println("\n--- AGREGAR LIBRO ---");
        
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        
        System.out.print("Año: ");
        int anio = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Género: ");
        String genero = scanner.nextLine();
        
        Libro libro = new Libro(titulo, autor, isbn, anio, genero);
        libros.add(libro);
        
        System.out.println("¡Libro agregado!");
    }
    
    /**
     * Listar todos los libros
     */
    public void listarLibros() {
        System.out.println("\n--- LISTA DE LIBROS ---");
        
        if (libros.isEmpty()) {
            System.out.println("No hay libros");
            return;
        }
        
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }
    
    /**
     * Buscar libro por título o autor
     */
    public void buscarLibro() {
        System.out.println("\n--- BUSCAR LIBRO ---");
        System.out.print("Buscar: ");
        String busqueda = scanner.nextLine().toLowerCase();
        
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.getTitulo().toLowerCase().contains(busqueda) ||
                libro.getAutor().toLowerCase().contains(busqueda)) {
                System.out.println(libro);
                encontrado = true;
            }
        }
        
        if (!encontrado) {
            System.out.println("No se encontraron libros");
        }
    }
    
    /**
     * Eliminar libro por ISBN
     */
    public void eliminarLibro() {
        System.out.println("\n--- ELIMINAR LIBRO ---");
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        
        boolean eliminado = false;
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIsbn().equals(isbn)) {
                libros.remove(i);
                System.out.println("¡Libro eliminado!");
                eliminado = true;
                break;
            }
        }
        
        if (!eliminado) {
            System.out.println("Libro no encontrado");
        }
    }
    
    /**
     * Prestar un libro
     */
    public void prestarLibro() {
        System.out.println("\n--- PRESTAR LIBRO ---");
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        
        System.out.print("Usuario: ");
        String usuario = scanner.nextLine();
        
        // Buscar libro
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn) && libro.isDisponible()) {
                Prestamo prestamo = new Prestamo(libro, usuario);
                prestamos.add(prestamo);
                libro.setDisponible(false);
                System.out.println("¡Préstamo registrado!");
                return;
            }
        }
        
        System.out.println("Libro no disponible o no encontrado");
    }
    
    /**
     * Devolver un libro
     */
    public void devolverLibro() {
        System.out.println("\n--- DEVOLVER LIBRO ---");
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getLibro().getIsbn().equals(isbn) && !prestamo.isDevuelto()) {
                prestamo.setDevuelto(true);
                prestamo.setFechaDevolucion(LocalDate.now());
                prestamo.getLibro().setDisponible(true);
                System.out.println("¡Libro devuelto!");
                return;
            }
        }
        
        System.out.println("Préstamo no encontrado");
    }
    
    /**
     * Ver préstamos activos
     */
    public void verPrestamos() {
        System.out.println("\n--- PRÉSTAMOS ---");
        
        for (Prestamo prestamo : prestamos) {
            if (!prestamo.isDevuelto()) {
                System.out.println(prestamo);
            }
        }
    }
    
    /**
     * Guardar datos en archivos
     */
    public void guardarDatos() {
        try (PrintWriter writer = new PrintWriter(archivoLibros)) {
            for (Libro libro : libros) {
                writer.println(libro.getTitulo() + "|" +
                           libro.getAutor() + "|" +
                           libro.getIsbn() + "|" +
                           libro.getAnio() + "|" +
                           libro.getGenero() + "|" +
                           libro.isDisponible());
            }
            System.out.println("Datos guardados");
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
    
    /**
     * Cargar datos desde archivos
     */
    public void cargarDatos() {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(archivoLibros))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split("\\|");
                if (partes.length >= 6) {
                    Libro libro = new Libro(partes[0], partes[1], partes[2],
                                   Integer.parseInt(partes[3]), partes[4]);
                    libro.setDisponible(Boolean.parseBoolean(partes[5]));
                    libros.add(libro);
                }
            }
            System.out.println("Datos cargados: " + libros.size() + " libros");
        } catch (Exception e) {
            System.out.println("No se encontraron datos anteriores");
        }
    }
}
```

---

## Cómo Ejecutar

1. Compilar:
   ```bash
   javac Biblioteca.java
   ```

2. Ejecutar:
   ```bash
   java Biblioteca
   ```

---

## Mejoras

- Agregar más opciones de búsqueda
- Mejores validaciones
- Dates de vencimiento
- Reportes de biblioteca
- Interfaz gráfica
- Base de datos real

---

## Resumen

Este proyecto integra:
- **POO**: Clases Libro, Prestamo, Biblioteca
- **Colecciones**: ArrayList para libros y préstamos
- **Archivos**: Persistencia con FileReader/FileWriter
- **Excepciones**: try-catch para manejo de errores

---

## Siguiente Nivel

¡Felicitaciones por completar el nivel intermedio! Ahora puedes continuar con el **[Nivel Avanzado - Spring Boot](../avanzado/README.md)**.