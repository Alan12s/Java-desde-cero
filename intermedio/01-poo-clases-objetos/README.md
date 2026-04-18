# Programación Orientada a Objetos - Clases y Objetos

## Índice
1. [¿Qué es la POO?](#qué-es-la-poo)
2. [Clases](#clases)
3. [Objetos](#objetos)
4. [Modificadores de Acceso](#modificadores-de-acceso)
5. [Constructores](#constructores)
6. [Getters y Setters](#getters-y-setters)
7. [Ejemplos Prácticos](#ejemplos-prácticos)
8. [Ejercicios](#ejercicios)

---

## ¿Qué es la POO?

La **Programación Orientada a Objetos (POO)** es un paradigma de programación que usa objetos para representar datos y comportamiento. Los objetos son entidades que combinan:
- **Estado** (datos): Variables llamadas "atributos"
- **Comportamiento** (acciones): Funciones llamadas "métodos"

```
┌─────────────────────────────────────────────────────┐
│              PROGRAMACIÓN ORIENTADA A OBJETOS         │
├─────────────────────────────────────────────────────┤
│                                                     │
│   CLASE (Molde/Plantilla)                          │
│   ├─ Atributos (datos)                             │
│   └─ Métodos (acciones)                            │
│                                                     │
│   OBJETO (Instancia real)                           │
│   └─ Valores específicos para los atributos         │
│                                                     │
└─────────────────────────────────────────────────────┘
```

### Los 4 pilares de la POO

1. **Encapsulamiento**: Proteger datos
2. **Herencia**: Reutilizar código
3. **Polimorfismo**: multiple formas
4. **Abstracción**: Simplificar complejidad

---

## Clases

Una **clase** es un plano o plantilla para crear objetos. Define qué atributos y métodos tendrá cada objeto.

### Sintaxis

```java
public class NombreClase {
    // ========================================
    // ATRIBUTOS (variables de la clase)
    // ========================================
    
    // modificador tipo nombre;
    private String nombre;
    private int edad;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    
    public NombreClase() {
        // inicialización
    }
    
    // ========================================
    // MÉTODOS
    // ========================================
    
    public void metodo() {
        // código
    }
}
```

### Ejemplo completo: Clase Persona

```java
/**
 * Clase Persona
 * 
 * Representa a una persona con nombre y edad
 */
public class Persona {
    
    // ========================================
    // ATRIBUTOS
    // ========================================
    
    // private = solo accesible dentro de esta clase
    private String nombre;
    private int edad;
    private double altura;
    private String genero;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    
    // Constructor sin parámetros
    public Persona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
        this.altura = 0.0;
        this.genero = "No especificado";
    }
    
    // Constructor con parámetros
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    // Constructor completo
    public Persona(String nombre, int edad, double altura, String genero) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.genero = genero;
    }
    
    // ========================================
    // MÉTODOS GETTER (leer atributos)
    // ========================================
    
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public double getAltura() {
        return altura;
    }
    
    public String getGenero() {
        return genero;
    }
    
    // ========================================
    // MÉTODOS SETTER (modificar atributos)
    // ========================================
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setEdad(int edad) {
        if (edad >= 0) {  // Validación
            this.edad = edad;
        }
    }
    
    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }
    
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    // ========================================
    // OTROS MÉTODOS
    // ========================================
    
    public void saludar() {
        System.out.println("Hola, me llamo " + nombre + " y tengo " + edad + " años");
    }
    
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
    
    public void cumplirAnos() {
        edad++;
    }
    
    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + 
               ", altura=" + altura + ", genero='" + genero + "'}";
    }
}
```

---

## Objetos

Un **objeto** es una instancia de una clase. Se crea usando la palabra clave `new`.

### Crear objetos

```java
public class CrearObjetos {
    
    public static void main(String[] args) {
        
        // ========================================
        // CREAR OBJETOS USANDO LA CLASE PERSONA
        // ========================================
        
        // Persona() = llamar al constructor sin parámetros
        Persona persona1 = new Persona();
        
        // Persona(String, int) = constructor con parámetros
        Persona persona2 = new Persona("Juan", 25);
        
        // Persona(String, int, double, String) = constructor completo
        Persona persona3 = new Persona("María", 30, 1.65, "F");
        
        // ========================================
        // USAR LOS OBJETOS
        // ========================================
        
        // Llamar método del objeto
        persona1.saludar();
        persona2.saludar();
        persona3.saludar();
        
        // Obtener atributos (getter)
        String nombre = persona3.getNombre();
        int edad = persona3.getEdad();
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        
        // Modificar atributos (setter)
        persona1.setNombre("Pedro");
        persona1.setEdad(35);
        
        // Verificar mayor de edad
        if (persona2.esMayorDeEdad()) {
            System.out.println(persona2.getNombre() + " es mayor de edad");
        }
        
        // Usar toString
        System.out.println(persona3);
    }
}
```

---

## Modificadores de Acceso

Controlan quién puede acceder a las clases, atributos, métodos y constructores.

| Modificador | Clase | Paquete | Subclase | Mundo |
|-------------|-------|--------|----------|-------|
| `public` | ✓ | ✓ | ✓ | ✓ |
| `protected` | ✓ | ✓ | ✓ | ✗ |
| (default) | ✓ | ✓ | ✗ | ✗ |
| `private` | ✓ | ✗ | ✗ | ✗ |

### Ejemplos

```java
public class ModificadoresAcceso {
    
    // ========================================
    // PUBLIC - Accesible desde cualquier lugar
    // ========================================
    
    public String nombrePublico;  // Cualquier clase puede acceder
    
    // ========================================
    // PRIVATE - Solo accesible desde esta clase
    // ========================================
    
    private String contrasenaPrivada;  // Solo esta clase puede acceder
    private int cuentaBancaria;
    
    // ========================================
    // PROTECTED - Accesible desde subclases
    // ========================================
    
    protected String informacionProtegida;  // Subclases pueden acceder
    
    // ========================================
    // DEFAULT (sin modificador) - Solo en el paquete
    // ========================================
    
    String variablePaquete;  // Solo clases del mismo paquete
    
    // ========================================
    // MÉTODOS CON DIFERENTES MODIFICADORES
    // ========================================
    
    public void metodoPublico() {
        // Cualquiera puede llamar
    }
    
    private void metodoPrivado() {
        // Solo esta clase puede llamar
    }
    
    protected void metodoProtegido() {
        // Subclases pueden llamar
    }
    
    // ========================================
    // GETTERS Y SETTERS (para acceder a private)
    // ========================================
    
    public String getContrasenaPrivada() {
        return contrasenaPrivada;
    }
    
    public void setContrasenaPrivada(String contrasena) {
        // Aquí podemos agregar validación
        this.contrasenaPrivada = contrasena;
    }
}
```

### Cuándo usar cada modificador

- **private**: Para atributos (siempre)
- **public**: Para métodos que necesitan ser accesibles
- **protected**: Para herencia
- **public static final**: Para constantes

```java
public class EjemploConstantes {
    
    // Constantes suelen ser public static final
    public static final double PI = 3.14159;
    public static final int EDAD_MINIMA = 18;
    public static final String NOMBRE_APP = "Mi Aplicación";
}
```

---

## Constructores

Un **constructor** es un método especial que se llama al crear un objeto. Inicializa el objeto.

### Características del constructor

1. Tiene el mismo nombre que la clase
2. No tiene tipo de retorno (ni void)
3. Se llama automáticamente con `new`

### Tipos de constructores

```java
public class Persona {
    
    private String nombre;
    private int edad;
    
    // ========================================
    // CONSTRUCTOR SIN PARÁMETROS (default)
    // ========================================
    
    public Persona() {
        this.nombre = "Anónimo";
        this.edad = 0;
    }
    
    // ========================================
    // CONSTRUCTOR CON PARÁMETROS
    // ========================================
    
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    // ========================================
    // SOBRECARGA DE CONSTRUCTORES
    // ========================================
    
    // Podemos tener múltiples constructores
    // con diferentes parámetros
    
    public Persona(String nombre) {
        this.nombre = nombre;
        this.edad = 0;
    }
    
    // Getters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
}
```

### Uso del constructor

```java
public class UsoConstructores {
    
    public static void main(String[] args) {
        
        // Constructor sin parámetros
        Persona p1 = new Persona();
        
        // Constructor con nombre y edad
        Persona p2 = new Persona("Juan", 25);
        
        // Constructor solo con nombre
        Persona p3 = new Persona("María");
        
        System.out.println(p1.getNombre()); // "Anónimo"
        System.out.println(p2.getNombre()); // "Juan"
        System.out.println(p3.getNombre()); // "María"
    }
}
```

---

## Getters y Setters

Métodos para **leer** y **modificar** atributos privados.

### Por qué usar getters y setters?

1. **Control**: Validar antes de asignar
2. **Protección**: Impedir acceso directo
3. **Flexibilidad**: Cambiar implementación sin romper código

### Ejemplo

```java
public class CuentaBancaria {
    
    // ========================================
    // ATRIBUTOS PRIVADOS
    // ========================================
    
    private String numeroCuenta;
    private double saldo;
    private String titular;
    private boolean activa;
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    
    public CuentaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0.0;
        this.activa = true;
        // Generar número aleatorio
        this.numeroCuenta = "CUENTA-" + (int)(Math.random() * 10000);
    }
    
    // ========================================
    // GETTERS
    // ========================================
    
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public String getTitular() {
        return titular;
    }
    
    public boolean isActiva() {  // boolean usa "is" en lugar de "get"
        return activa;
    }
    
    // ========================================
    // SETTERS CON VALIDACIÓN
    // ========================================
    
    public void setSaldo(double saldo) {
        // Validar que el saldo no sea negativo
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Error: El saldo no puede ser negativo");
        }
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    // ========================================
    // MÉTODOS DE NEGOCIO
    // ========================================
    
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito de " + cantidad + " realizado");
        } else {
            System.out.println("Error: La cantidad debe ser positiva");
        }
    }
    
    public void extraer(double cantidad) {
        if (cantidad > 0 && saldo >= cantidad) {
            saldo -= cantidad;
            System.out.println("Extracción de " + cantidad + " realizada");
        } else {
            System.out.println("Error: No se puede extraer");
        }
    }
    
    public void mostrarInformacion() {
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Activa: " + activa);
    }
}
```

### Usar la clase

```java
public class UsoCuentaBancaria {
    
    public static void main(String[] args) {
        
        // Crear cuenta
        CuentaBancaria cuenta = new CuentaBancaria("Juan Pérez");
        
        // Mostrar información inicial
        cuenta.mostrarInformacion();
        
        // Depositar dinero
        System.out.println("\n--- Depósito ---");
        cuenta.depositar(1000);
        
        // Extraer dinero
        System.out.println("\n--- Extracción ---");
        cuenta.extraer(300);
        
        // Mostrar saldo final
        System.out.println("\n--- Saldo Final ---");
        System.out.println("Saldo: " + cuenta.getSaldo());
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Libro

```java
public class Libro {
    
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private int paginas;
    private boolean prestado;
    
    // Constructor
    public Libro(String titulo, String autor, int anio, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anio;
        this.paginas = paginas;
        this.prestado = false;
    }
    
    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isPrestado() { return prestado; }
    
    // Setters
    public void setPrestado(boolean prestado) { this.prestado = prestado; }
    
    // Métodos
    public void prestado() {
        this.prestado = true;
    }
    
    public void devolver() {
        this.prestado = false;
    }
    
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + anioPublicacion);
        System.out.println("Páginas: " + paginas);
        System.out.println("Prestado: " + (prestado ? "Sí" : "No"));
    }
}
```

### Ejemplo 2: Universidad (con múltiples clases)

```java
public class Estudiante {
    
    private String nombre;
    private String carrera;
    private int semestre;
    
    public Estudiante(String nombre, String carrera) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = 1;
    }
    
    // Getters y Setters
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }
    public int getSemestre() { return semestre; }
    
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    
    public void avanzarSemestre() {
        this.semestre++;
    }
    
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
    }
}
```

---

## Ejercicios

### Ejercicio 1: Clase Coche
Crea una clase `Coche` con:
- Marca, modelo, año, precio
- Constructor(es)
- Getters y setters
- Método para calcular antigüedad

### Ejercicio 2: Clase Cliente
Crea una clase `Cliente` para un banco:
- Nombre, ID, saldo
- Métodos: depositar, extraer, consultar saldo
- Validar que el saldo no sea negativo

### Ejercicio 3: Clase Producto
Crea una clase `Producto` para una tienda:
- Nombre, precio, cantidad en stock
- Aplicar descuento con validación
- No permitir stock negativo

### Ejercicio 4: Relación de clases
Crea un sistema simple:
- Clase Universidad
- Clase Estudiante
- Clase Profesor

### Ejercicio 5: Calculadora como clase
Convierte la calculadora del proyecto básico en una clase con métodos estáticos.

---

## Resumen

- **Clase**: Plano para crear objetos
- **Objeto**: Instancia de una clase
- **Encapsulamiento**: Proteger datos con private
- **Constructor**: Inicializar objetos
- **Getters/Setters**: Acceder a atributos privados

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Herencia y Polimorfismo](../02-herencia-polimorfismo/README.md)**.