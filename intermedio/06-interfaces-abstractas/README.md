# Interfaces y Clases Abstractas en Java

## Índice
1. [Diferencia Principal](#diferencia-principal)
2. [Interfaces](#interfaces)
3. [Clases Abstractas](#clases-abstractas)
4. [Cuándo usar cada uno](#cuándo-usar-cada-uno)
5. [Ejemplos Prácticos](#ejemplos-prácticos)
6. [Ejercicios](#ejercicios)

---

## Diferencia Principal

| Característica | Interfaz | Clase Abstracta |
|-----------------|----------|----------------|
| **Herencia** | Una clase puede implementar múltiples interfaces | Solo puede heredar de una clase |
| **Métodos** | Solo declaraciones ( hasta Java 7) | Puede tener métodos concretos |
| **Constructores** | No | Sí |
| **Variables** | Solo constantes (static final) | Cualquier tipo |
| **Multiple** | Sí | No |

---

## Interfaces

Una **interfaz** es un contrato que define qué métodos debe implementar una clase.

### Definir una interfaz

```java
/**
 * Interfaz que define comportamiento de un animal
 */
public interface Animal {
    
    // Los métodos son automáticamente abstractos públicos
    void comer();
    void dormir();
    
    // Java 8+: métodos default (con implementación)
    default void sonido() {
        System.out.println("*sonido genérico*");
    }
    
    // Java 8+: métodos estáticos
    static void info() {
        System.out.println("Interfaz Animal");
    }
}
```

### Implementar una interfaz

```java
public class Perro implements Animal {
    
    @Override
    public void comer() {
        System.out.println("El perro come croquetas");
    }
    
    @Override
    public void dormir() {
        System.out.println("El perro duerme en su cama");
    }
    
    @Override
    public void sonido() {
        System.out.println("Guau guau!");
    }
}

public class Gato implements Animal {
    
    @Override
    public void comer() {
        System.out.println("El gato come pescado");
    }
    
    @Override
    public void dormir() {
        System.out.println("El gato duerme donde quiere");
    }
}
```

### Usar interfaces

```java
public class UsoInterfaces {
    
    public static void main(String[] args) {
        
        // Polimorfismo con interfaces
        Animal[] animales = new Animal[2];
        animales[0] = new Perro();
        animales[1] = new Gato();
        
        for (Animal animal : animales) {
            animal.comer();
            animal.dormir();
            animal.sonido();  // Cada uno con su sonido
        }
    }
}
```

### Multiple interfaces

```java
public interface Volador {
    void volar();
}

public interface Nadador {
    void nadar();
}

// Una clase puede implementar múltiples interfaces
public class Pato implements Volador, Nadador {
    
    @Override
    public void volar() {
        System.out.println("El pato vuela");
    }
    
    @Override
    public void nadar() {
        System.out.println("El pato nada");
    }
}
```

---

## Clases Abstractas

Una **clase abstracta** es una clase que no puede instanciarse directamente.

### Definir clase abstracta

```java
public abstract class Figura {
    
    // Constructor (solo para subclases)
    public Figura() {
    }
    
    // Método abstracto (sin implementación)
    public abstract double area();
    
    // Método concreto (con implementación)
    public void dibujar() {
        System.out.println("Dibujando figura...");
    }
}
```

### Heredar de clase abstracta

```java
public class Circulo extends Figura {
    
    private double radio;
    
    public Circulo(double radio) {
        this.radio = radio;
    }
    
    @Override
    public double area() {
        return Math.PI * radio * radio;
    }
}

public class Rectangulo extends Figura {
    
    private double ancho;
    private double alto;
    
    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    
    @Override
    public double area() {
        return ancho * alto;
    }
}
```

### Usar clases abstractas

```java
public class UsoAbstractas {
    
    public static void main(String[] args) {
        
        Figura[] figuras = new Figura[2];
        figuras[0] = new Circulo(5);
        figuras[1] = new Rectangulo(4, 3);
        
        for (Figura f : figuras) {
            System.out.println("Área: " + f.area());
            f.dibujar();
        }
    }
}
```

---

## Cuándo usar cada uno

### Usar INTERFAZ cuando:
- Muchas clases no relacionadas necesitan el mismo comportamiento
- Necesitas múltiples herencia
- Define un contrato sin implementación

### Usar CLASE ABSTRACTA cuando:
- Clases relacionadas comparten código
- Necesitas constructores o métodos concretos
- Una sola herencia es suficiente

```java
// INTERFAZ - comportamiento genérico
public interface Serializador {
    String serializar();
    Object deserializar(String datos);
}

// CLASE ABSTRACTA - código compartido
public abstract class Figura {
    // Código común para todas las figuras
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Sistema de pagos

```java
public interface MetodoPago {
    boolean procesar(double monto);
    double getComision();
}

public class TarjetaCredito implements MetodoPago {
    
    @Override
    public boolean procesar(double monto) {
        System.out.println("Procesando $" + monto + " con tarjeta");
        return true;
    }
    
    @Override
    public double getComision() {
        return 0.05;  // 5%
    }
}

public class PayPal implements MetodoPago {
    
    @Override
    public boolean procesar(double monto) {
        System.out.println("Procesando $" + monto + " con PayPal");
        return true;
    }
    
    @Override
    public double getComision() {
        return 0.03;  // 3%
    }
}
```

### Ejemplo 2: Empleados

```java
public abstract class Empleado {
    
    protected String nombre;
    protected double salario;
    
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }
    
    public abstract double calcularBono();
    
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: $" + salario);
        System.out.println("Bono: $" + calcularBono());
    }
}

public class EmpleadoTiempoCompleto extends Empleado {
    
    public EmpleadoTiempoCompleto(String nombre, double salario) {
        super(nombre, salario);
    }
    
    @Override
    public double calcularBono() {
        return salario * 0.10;
    }
}

public class EmpleadoContrato extends Empleado {
    
    public EmpleadoContrato(String nombre, double salario) {
        super(nombre, salario);
    }
    
    @Override
    public double calcularBono() {
        return 0;  // Sin bono
    }
}
```

---

## Ejercicios

### Ejercicio 1: Interfaces de movimiento
Crea una interfaz Volador y Nadador con sus implementaciones.

### Ejercicio 2: Figuras geométricas
Crea una clase abstracta Figura con métodos concretos.

### Ejercicio 3: Sistema de notificaciones
Crea interfaces para Email, SMS y Push notification.

### Ejercicio 4: Empleados
Usa una clase abstracta para diferentes tipos de empleados.

### Ejercicio 5: Comparadores
Crea una interfaz Comparador paraordenar objetos.

---

## Resumen

- **Interfaz**: Contrato, múltiples herencia, sin implementación
- **Clase Abstracta**: Código compartido, una herencia
- Elegir según la situación específica

---

## Siguiente Tema

Ahora harás los **[Ejercicios de Práctica](../07-ejercicios/README.md)** del nivel intermedio.