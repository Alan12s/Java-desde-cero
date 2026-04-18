# Ejercicios de Práctica - Nivel Intermedio

## Indice
1. [Ejercicios de POO](#ejercicios-de-poo)
2. [Ejercicios de Herencia](#ejercicios-de-herencia)
3. [Ejercicios de Excepciones](#ejercicios-de-excepciones)
4. [Ejercicios de Colecciones](#ejercicios-de-colecciones)
5. [Ejercicios de Archivos](#ejercicios-de-archivos)
6. [Ejercicios de Interfaces](#ejercicios-de-interfaces)

---

## Ejercicios de POO

### Ejercicio 1: Clase Persona
Crea una clase Persona con:
- nombre, edad, email (privados)
- Constructor
- Getters y Setters
- metodo mostrar()

```java
// SOLUCION:
class Persona {
    private String nombre;
    private int edad;
    private String email;
    
    public Persona(String nombre, int edad, String email) {
        this.nombre = nombre;
        this.edad = edad;
        this.email = email;
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public void mostrar() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Email: " + email);
    }
}

public class EjercicioPOO01 {
    public static void main(String[] args) {
        Persona p = new Persona("Juan", 25, "juan@email.com");
        p.mostrar();
    }
}
```

### Ejercicio 2: Clase Cuenta Bancaria
Crea una clase CuentaBancaria con:
- numeroCuenta, saldo, titular
- metodos: depositar(), extraer(), consultarSaldo()

### Ejercicio 3: Clase Produto
Crea una clase Producto con:
- codigo, nombre, precio, stock
- descuento del 10% si stock > 50

### Ejercicio 4: Biblioteca de CDs
Crea una clase CD con:
- titulo, artista, anio, duracion
- Metodo para verificar si es antiguo (anio < 2000)

### Ejercicio 5: Calculadora con POO
Crea una clase Calculadora con:
- memoria interna
- operaciones: sumar, restar, multiplicar, dividir
- metodo clear() para reiniciar

---

## Ejercicios de Herencia

### Ejercicio 1: Figuras geometricas
Crea una jerarquia:
- Figura (clase padre abstracta)
- Circulo (extends Figura)
- Rectangulo (extends Figura)
- Triangulo (extends Figura)

```java
// SOLUCION:
abstract class Figura {
    public abstract double area();
}

class Circulo extends Figura {
    private double radio;
    
    public Circulo(double radio) {
        this.radio = radio;
    }
    
    public double area() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Figura {
    private double base, altura;
    
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    
    public double area() {
        return base * altura;
    }
}

public class EjercicioHerencia01 {
    public static void main(String[] args) {
        Figura f1 = new Circulo(5);
        Figura f2 = new Rectangulo(4, 6);
        
        System.out.println("Area circulo: " + f1.area());
        System.out.println("Area rectangulo: " + f2.area());
    }
}
```

### Ejercicio 2: Empleados
- Empleado (padre)
- Gerente (hereda)
- Vendedor (hereda)
- Secretaria (hereda)

### Ejercicio 3: Animales
- Animal (padre)
- Perro (hereda)
- Gato (hereda)
- Pajaro (hereda)

### Ejercicio 4: Vehicles
- Vehiculo (padre)
- Coche (hereda)
- Moto (hereda)
- Camion (hereda)

### Ejercicio 5: Productos tienda
- Producto (padre)
- Libro (hereda)
- Electronico (hereda)
- Ropa (hereda)

---

## Ejercicios de Excepciones

### Ejercicio 1: Division segura
Maneja ArithmeticException al dividir por cero.

```java
// SOLUCION:
public class EjercicioExcepcion01 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        
        try {
            int resultado = a / b;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division por cero");
        }
    }
}
```

### Ejercicio 2: ArrayIndexOutOfBounds
Accede a un indice fuera del array.

### Ejercicio 3: NullPointerException
Maneja referencia nula.

### Ejercicio 4: NumberFormatException
Convierte texto no numerico a numero.

### Ejercicio 5: Excepcion personalizada
Crea tu propia exception EdadInvalidaException.

---

## Ejercicios de Colecciones

### Ejercicio 1: ArrayList de nombres
Crea una lista de nombres y ordenala.

```java
// SOLUCION:
import java.util.ArrayList;
import java.util.Collections;

public class EjercicioColecciones01 {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Pedro");
        
        Collections.sort(nombres);
        System.out.println(nombres);
    }
}
```

### Ejercicio 2: HashMap de precios
Usa un HashMap para productos y precios.

### Ejercicio 3: HashSet sin duplicados
Elimina duplicados de una lista.

### Ejercicio 4: ArrayList de objetos
Lista de objetos Persona.

### Ejercicio 5: Cola de procesos
Simula una cola FIFO.

---

## Ejercicios de Archivos

### Ejercicio 1: Escribir archivo
Escribe texto en un archivo.

```java
// SOLUCION:
import java.io.FileWriter;
import java.io.IOException;

public class EjercicioArchivo01 {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("salida.txt");
            fw.write("Hola mundo");
            fw.close();
            System.out.println("Archivo escrito");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

###Ejercicio 2: Leer archivo
Lee contenido de un archivo.

### Ejercicio 3: Agregar a archivo
Append sin borrar contenido.

### Ejercicio 4: Copiar archivo
Copia un archivo a otro.

### Ejercicio 5: Contar lineas
Cuenta lineas de un archivo.

---

## Ejercicios de Interfaces

### Ejercicio 1: Figuras con interfaz
Crea interfaz Dibujable.

```java
// SOLUCION:
interface Dibujable {
    void dibujar();
}

class Circulo implements Dibujable {
    public void dibujar() {
        System.out.println("Drawing circle");
    }
}

public class EjercicioInterfaz01 {
    public static void main(String[] args) {
        Dibujable d = new Circulo();
        d.dibujar();
    }
}
```

### Ejercicio 2: Interface Comparable
Compara objetos Persona.

### Ejercicio 3: Multiple interfaz
Implementa varias interfaces.

### Ejercicio 4: Interface Cloneable
Clona objetos.

### Ejercicio 5: Interface Predicate
Filtra elementos.

---

## Siguiente Tema

En el siguiente tema haras el **[Proyecto Mediano: Biblioteca](../08-proyecto-mediano/README.md)**.

---

## Soluciones

Las soluciones estan en los archivos .java de cada ejercicio.