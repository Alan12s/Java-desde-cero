# Herencia y Polimorfismo en Java

## Índice
1. [¿Qué es la Herencia?](#qué-es-la-herencia)
2. [Clase Padre e Hija](#clase-padre-e-hija)
3. [La palabra clave extends](#la-palabra-clave-extends)
4. [La palabra clave super](#la-palabra-clave-super)
5. [Sobreescritura de Métodos](#sobreescritura-de-métodos)
6. [Polimorfismo](#polimorfismo)
7. [Clases Abstractas](#clases-abstractas)
8. [Ejemplos Prácticos](#ejemplos-prácticos)
9. [Ejercicios](#ejercicios)

---

## ¿Qué es la Herencia?

La **herencia** es un mecanismo que permite crear una clase basada en otra clase existente. La clase nueva (hija) hereda todos los atributos y métodos de la clase existente (padre).

```
┌─────────────────────────────────────────────────────┐
│                 HERENCIA                            │
├─────────────────────────────────────────────────────┤
│                                                     │
│              ANIMAL (Clase Padre)                   │
│         ┌──────────────────────┐                 │
│         │  - nombre             │                 │
│         │  - edad              │                 │
│         │  + comer()           │                 │
│         │  + dormir()         │                 │
│         └──────────────────────┘                 │
│                    △                             │
│                    │ hereda                    │
│         ┌──────────┴───────────┐                │
│         │                      │                 │
│    PERRO              GATO                    │
│    (Clase Hija)       (Clase Hija)           │
│  + ladrar()        + maullar()               │
│  + buscar()                              │
│                                             │
└─────────────────────────────────────────────────────┘
```

### Beneficios de la herencia

1. **Reutilización**: No duplicar código
2. **Mantenimiento**: Cambios en un solo lugar
3. **Organización**: Jerarquía lógica
4. **Polimorfismo**: Tratar objetos diferentes igual

---

## Clase Padre e Hija

### Clase Padre (Superclase)

```java
/**
 * Clase Persona - Clase padre/base
 */
public class Persona {
    
    // Atributos protegidos para que las subclases hereden
    protected String nombre;
    protected int edad;
    protected String direccion;
    
    // Constructor
    public Persona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
    }
    
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    // Métodos
    public void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
}
```

### Clase Hija (Subclase)

```java
/**
 * Clase Empleado hereda de Persona
 * Un empleado ES UNA PERSONA (relación "es un")
 */
public class Empleado extends Persona {
    
    // Atributos propios de Empleado
    private double salario;
    private String departamento;
    
    // Constructor de Empleado
    public Empleado() {
        super();  // Llama al constructor de Persona
        this.salario = 0;
        this.departamento = "Sin asignar";
    }
    
    public Empleado(String nombre, int edad, double salario) {
        super(nombre, edad);  // Llama al constructor de Persona
        this.salario = salario;
    }
    
    // Getter propio
    public double getSalario() {
        return salario;
    }
    
    // Setter propio
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    // Método propio de Empleado
    public void trabajar() {
        System.out.println(nombre + " está trabajando");
    }
    
    // Override (sobreescribir) método de Persona
    @Override
    public void saludar() {
        System.out.println("Hola, soy " + nombre + " y trabajo en " + departamento);
    }
}
```

---

## La palabra clave extends

Se usa para crear una clase hija que hereda de una clase padre.

```java
// Sintaxis
public class ClaseHija extends ClasePadre {
    // atributos y métodos propios
}
```

### Ejemplo completo

```java
public class EjemploHerencia {
    
    public static void main(String[] args) {
        
        // Crear objeto Persona
        System.out.println("=== CREAR PERSONA ===");
        Persona p1 = new Persona("Juan", 30);
        p1.saludar();
        
        // Crear objeto Empleado
        System.out.println("\n=== CREAR EMPLEADO ===");
        Empleado e1 = new Empleado("María", 28, 50000);
        
        // Usar métodos heredados
        e1.saludar();  // Sobreescrito
        System.out.println("Nombre: " + e1.getNombre());  // Heredado
        System.out.println("Edad: " + e1.getEdad());    // Heredado
        
        // Usar métodos propios
        e1.trabajar();
        System.out.println("Salario: $" + e1.getSalario());
        
        // Usar instanceof
        System.out.println("\n=== instanceof ===");
        System.out.println("e1 es persona: " + (e1 instanceof Persona));
        System.out.println("e1 es empleado: " + (e1 instanceof Empleado));
        System.out.println("p1 es empleado: " + (p1 instanceof Empleado));
    }
}
```

---

## La palabra clave super

Se usa para:
1. Llamar al constructor de la clase padre
2. Acceder a métodos de la clase padre

```java
public class Animal {
    
    protected String nombre;
    
    public Animal() {
        this.nombre = "Animal";
    }
    
    public Animal(String nombre) {
        this.nombre = nombre;
    }
    
    public void comer() {
        System.out.println(nombre + " está comiendo");
    }
    
    public void sonido() {
        System.out.println("*sonido genérico*");
    }
}

public class Perro extends Animal {
    
    private String raza;
    
    public Perro() {
        super();  // Llama al constructor de Animal()
    }
    
    public Perro(String nombre, String raza) {
        super(nombre);  // Llama al constructor Animal(nombre)
        this.raza = raza;
    }
    
    @Override
    public void sonido() {
        super.sonido();  // Llama al método de la clase padre
        System.out.println(nombre + " dice: Güf!");
    }
    
    public void ladrar() {
        System.out.println(nombre + " está ladrando");
    }
}
```

---

## Sobreescritura de Métodos

**Override** permite redefinir un método de la clase padre en la clase hija.

```java
/**
 * Clase Padre
 */
public class Figura {
    
    public double area() {
        return 0;
    }
    
    public void dibujar() {
        System.out.println("Dibujando figura...");
    }
}

/**
 * Clase Hija - Sobreescribe area()
 */
public class Circulo extends Figura {
    
    private double radio;
    
    public Circulo(double radio) {
        this.radio = radio;
    }
    
    @Override  // Anotación - indica que sobreescribimos
    public double area() {
        return Math.PI * radio * radio;
    }
}

/**
 * Clase Hija - Sobreescribe area()
 */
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

### Reglas para sobreescribir

1. Mismo nombre
2. Mismos parámetros
3. Mismo tipo de retorno
4. No puede ser más restrictivo

```java
public class UsoOverride {
    
    public static void main(String[] args) {
        
        Figura f1 = new Circulo(5);
        Figura f2 = new Rectangulo(4, 3);
        Figura f3 = new Figura();
        
        System.out.println("Área círculo: " + f1.area());
        System.out.println("Área rectángulo: " + f2.area());
        System.out.println("Área figura: " + f3.area());
    }
}
```

---

## Polimorfismo

El **polimorfismo** permite que objetos de diferentes clases se traten de manera uniforme.

### Tipos de polimorfismo

1. **Tiempo de compilación** (sobrecarga)
2. **Tiempo de ejecución** (override)

### Ejemplo de polimorfismo

```java
public class Polimorfismo {
    
    public static void main(String[] args) {
        
        // Array polimórfico
        Figura[] figuras = new Figura[3];
        
        figuras[0] = new Circulo(5);
        figuras[1] = new Rectangulo(4, 3);
        figuras[2] = new Figura();
        
        // Mismo método, diferente comportamiento
        System.out.println("=== POLIMORFISMO ===");
        for (Figura f : figuras) {
            System.out.println("Área: " + f.area());
        }
        
        // Método que acepta cualquier figura
        System.out.println("\n=== MÉTODO POLIMÓRFICO ===");
        imprimirArea(new Circulo(3));
        imprimirArea(new Rectangulo(2, 4));
    }
    
    // Método que acepta cualquier subclase de Figura
    public static void imprimirArea(Figura f) {
        System.out.println("Área: " + f.area());
    }
}
```

### Casting de objetos

```java
public class Casting {
    
    public static void main(String[] args) {
        
        // Upcasting (implícito) - subclase a padre
        Figura f = new Circulo(5);  // Upcasting
        
        // Downcasting (explícito) - padre a subclase
        Circulo c = (Circulo) f;    // Necesario indicar tipo
        
        // Verificar antes de hacer casting
        if (f instanceof Circulo) {
            Circulo c2 = (Circulo) f;
            System.out.println("Radio: " + c2.getClass());
        }
    }
}
```

---

## Clases Abstractas

Una **clase abstracta** no puede instanciarse directamente. Sirve como clase padre para otras.

```java
/**
 * Clase abstracta - no se puede instanciar
 */
public abstract class Vehiculo {
    
    protected String marca;
    protected String modelo;
    
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
    
    // Método abstracto - obligatorio implementar en subclases
    public abstract void acelerar();
    
    public abstract void Frenar();
    
    // Método concreto - opcional sobreescribir
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }
}

/**
 * Subclase debe implementar los métodos abstractos
 */
public class Coche extends Vehiculo {
    
    private int puertas;
    
    public Coche(String marca, String modelo, int puertas) {
        super(marca, modelo);
        this.puertas = puertas;
    }
    
    @Override
    public void acelerar() {
        System.out.println("Coche acelerando...");
    }
    
    @Override
    public void Frenar() {
        System.out.println("Coche frenando...");
    }
    
    public int getPuertas() {
        return puertas;
    }
}

/**
 * Otra subclase
 */
public class Moto extends Vehiculo {
    
    private boolean tieneSidecar;
    
    public Moto(String marca, String modelo, boolean sidecar) {
        super(marca, modelo);
        this.tieneSidecar = sidecar;
    }
    
    @Override
    public void acelerar() {
        System.out.println("Moto acelerando...");
    }
    
    @Override
    public void Frenar() {
        System.out.println("Moto frenando...");
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Sistema de empleados

```java
public class SistemaEmpleados {
    
    public static void main(String[] args) {
        
        // Array de empleados
        Persona[] personas = new Persona[4];
        
        personas[0] = new Persona("Juan", 30);
        personas[1] = new Empleado("María", 28, 50000);
        personas[2] = new Persona("Pedro", 25);
        personas[3] = new Empleado("Ana", 32, 60000);
        
        // Polimorfismo - mismo método, diferente comportamiento
        System.out.println("=== SALUDOS ===");
        for (Persona p : personas) {
            p.saludar();  // Cada uno saluda a su manera
        }
    }
}
```

### Ejemplo 2: Figuras geométricas

```java
public class FigurasDemo {
    
    public static void main(String[] args) {
        
        // Crear diferentes figuras
        Figura[] figuras = {
            new Circulo(5),
            new Rectangulo(4, 3),
            new Circulo(2),
            new Rectangulo(6, 2)
        };
        
        // Calcular área total
        double areaTotal = 0;
        
        for (Figura f : figuras) {
            areaTotal += f.area();
        }
        
        System.out.println("Área total: " + areaTotal);
    }
}
```

---

## Ejercicios

### Ejercicio 1: Animales
Crea una jerarquía:
- Animal (padre)
- Perro (hereda)
- Gato (hereda)
- Ave (hereda)

### Ejercicio 2: Formas geométricas
- Figura (abstracta)
- Triángulo (hereda)
- Cuadrado (hereda)

### Ejercicio 3: Banco
- Cuenta (padre)
- CuentaAhorro (hija)
- CuentaCorriente (hija)

### Ejercicio 4: Universidad
- Persona (abstracta)
- Estudiante (hereda, con carrera)
- Profesor (hereda, con departamento)

### Ejercicio 5: Vehículos
- Vehiculo (abstracta)
- Coche (hereda)
- Bicicleta (hereda)

---

## Resumen

- **Herencia**: `extends` para heredar de otra clase
- **super**: Llamar a constructor/método padre
- **Override**: Redefinir método de la clase padre
- **Polimorfismo**: Tratar objetos diferentes igual
- **Abstract**: Clase que no se puede instanciar

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Excepciones](../03-excepciones/README.md)**.