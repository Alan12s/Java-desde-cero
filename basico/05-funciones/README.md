# Funciones y Métodos en Java

## Índice
1. [¿Qué son las Funciones?](#qué-son-las-funciones)
2. [Estructura de un Método](#estructura-de-un-método)
3. [Tipos de Métodos](#tipos-de-métodos)
4. [Parámetros y Argumentos](#parámetros-y-argumentos)
5. [Valor de Retorno](#valor-de-retorno)
6. [Sobrecarga de Métodos](#sobrecarga-de-métodos)
7. [Ejemplos Prácticos](#ejemplos-prácticos)
8. [Ejercicios](#ejercicios)

---

## ¿Qué son las Funciones?

Una **función** (en Java llamada **método**) es un bloque de código reutilizable que realiza una tarea específica. En lugar de escribir el mismo código varias veces, creamos una función y la llamamos cuando la necesitamos.

```
┌─────────────────────────────────────────────────────┐
│              FUNCIONES/MÉTODOS                     │
├─────────────────────────────────────────────────────┤
│                                                     │
│  saludar();        // Llamar a la función           │
│                                                     │
│  int resultado = sumar(5, 3); // Con retorno       │
│                                                     │
└─────────────────────────────────────────────────────┘
```

### Beneficios de usar funciones:

1. **Código reutilizable**: Escribir una vez, usar muchas veces
2. **Código organizado**: Estructura modular
3. **Más fácil de mantener**: Cambios en un solo lugar
4. **Evita código duplicado**: No repetiras lo mismo

---

## Estructura de un Método

```java
/**
 * Estructura completa de un método en Java
 */

// Modificador de acceso (public, private, protected)
// Tipo de retorno (void si no retorna nada)
// Nombre del método (verbo en camelCase)
// Parámetros (entre paréntesis)
// Excepciones (opcional)
// Cuerpo del método

public int sumar(int a, int b) {
    // cuerpo del método
    return a + b;  // valor de retorno
}
```

### Partes de un método:

| Parte | Descripción |
|-------|------------|
| `public` | Modificador de acceso |
| `int` | Tipo de retorno |
| `sumar` | Nombre del método |
| `(int a, int b)` | Parámetros |
| `{ ... }` | Cuerpo |
| `return` | Retorna un valor |

### Ejemplo completo:

```java
public class DefinicionMetodos {
    
    /**
     * Método sin retorno (void)
     * Imprime un saludo en pantalla
     */
    public static void saludar() {
        System.out.println("¡Hola! Bienvenido al curso de Java");
    }
    
    /**
     * Método con parámetros
     * @param nombre El nombre del usuario
     */
    public static void saludarPersona(String nombre) {
        System.out.println("¡Hola " + nombre + "!");
    }
    
    /**
     * Método con retorno
     * @param a Primer número
     * @param b Segundo número
     * @return La suma de a + b
     */
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    /**
     * Método principal - punto de entrada
     */
    public static void main(String[] args) {
        saludar();                      // Llamar método sin retorno
        saludarPersona("Juan");         // Llamar con argumento
        int resultado = sumar(5, 3);  // Llamar con retorno
        System.out.println("Resultado: " + resultado);
    }
}
```

---

## Tipos de Métodos

### 1. Sin retorno (void)

```java
public class MetodoVoid {
    
    // Método que no retorna nada
    public static void mostrarMensaje(String mensaje) {
        System.out.println("Mensaje: " + mensaje);
    }
    
    public static void main(String[] args) {
        mostrarMensaje("Hola mundo");
        mostrarMensaje("Aprendiendo Java");
    }
}
```

### 2. Con retorno de tipo primitivo

```java
public class MetodoConRetorno {
    
    // Retorna un int
    public static int obtenerDoble(int numero) {
        return numero * 2;
    }
    
    // Retorna un double
    public static double calcularAreaCirculo(double radio) {
        return Math.PI * radio * radio;
    }
    
    // Retorna un boolean
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    // Retorna un String
    public static String obtenerSaludo(String nombre) {
        return "Hola " + nombre + ", bienvenido";
    }
    
    public static void main(String[] args) {
        int doble = obtenerDoble(5);
        System.out.println("Doble de 5: " + doble);
        
        double area = calcularAreaCirculo(3);
        System.out.println("Área círculo radio 3: " + area);
        
        boolean par = esPar(4);
        System.out.println("4 es par: " + par);
        
        String saludo = obtenerSaludo("María");
        System.out.println(saludo);
    }
}
```

### 3. Con múltiples parámetros

```java
public class MultiplesParametros {
    
    // Método con múltiples parámetros
    public static int sumar(int a, int b, int c) {
        return a + b + c;
    }
    
    // Método con diferentes tipos
    public static String infoPersona(String nombre, int edad, double altura) {
        return nombre + ", " + edad + " años, " + altura + "m";
    }
    
    // Método sin parámetros
    public static int generarNumero() {
        return (int) (Math.random() * 100);
    }
    
    public static void main(String[] args) {
        int suma = sumar(1, 2, 3);
        System.out.println("Suma: " + suma);
        
        String info = infoPersona("Juan", 25, 1.75);
        System.out.println(info);
        
        int aleatorio = generarNumero();
        System.out.println("Número aleatorio: " + aleatorio);
    }
}
```

### 4. Métodos estáticos vs de instancia

```java
public class MetodosEstaticos {
    
    // Método estático - no necesita objeto
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    // Método de instancia - necesita un objeto
    public int restar(int a, int b) {
        return a - b;
    }
    
    public static void main(String[] args) {
        // Llamar método estático directamente
        int resultado = sumar(10, 5);
        System.out.println("Estático: " + resultado);
        
        // Llamar método de instancia - crear objeto primero
        MetodosEstaticos obj = new MetodosEstaticos();
        int resultado2 = obj.restar(10, 5);
        System.out.println("Instancia: " + resultado2);
    }
}
```

---

## Parámetros y Argumentos

### Parámetros formales vs Argumentos reales

- **Parámetros formales**: Variables en la definición del método
- **Argumentos reales**: Valores cuando se llama al método

```java
public class ParametrosYArgumentos {
    
    /**
     * a y b son PARÁMETROS FORMALES
     */
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    public static void main(String[] args) {
        /**
         * 5 y 3 son ARGUMENTOS REALES
         */
        int resultado = sumar(5, 3);  // 5 y 3 se pasan como argumentos
        System.out.println(resultado);
    }
}
```

### Tipos de parámetros

```java
public class TiposParametros {
    
    // Parámetro de tipo primitivo
    public static void duplicar(int numero) {
        numero = numero * 2;
        System.out.println("Dentro: " + numero);
    }
    
    // Parámetro de tipo referencia (String, Array, Objeto)
    public static void cambiarNombre(String nombre) {
        nombre = "Juan modificado";
    }
    
    // Parámetro varargs (número variable de argumentos)
    public static int sumarTodo(int... numeros) {
        int suma = 0;
        for (int n : numeros) {
            suma += n;
        }
        return suma;
    }
    
    public static void main(String[] args) {
        int x = 5;
        duplicar(x);
        System.out.println("Fuera: " + x);  // sigue siendo 5 (se copia el valor)
        
        String nombre = "María";
        cambiarNombre(nombre);
        System.out.println("Nombre: " + nombre);  // sigue igual (Strings son inmutables)
        
        // varargs - cualquier número de argumentos
        System.out.println(sumarTodo(1, 2, 3));        // 6
        System.out.println(sumarTodo(1, 2, 3, 4, 5)); // 15
        System.out.println(sumarTodo());                  // 0
    }
}
```

### Pasar arrays como parámetros

```java
public class ParametrosArray {
    
    public static void mostrarArray(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Elemento " + i + ": " + numeros[i]);
        }
    }
    
    public static int[] obtenerPares() {
        int[] pares = new int[5];
        for (int i = 0; i < 5; i++) {
            pares[i] = (i + 1) * 2;
        }
        return pares;
    }
    
    public static void main(String[] args) {
        int[] misNumeros = {1, 2, 3, 4, 5};
        mostrarArray(misNumeros);
        
        int[] pares = obtenerPares();
        mostrarArray(pares);
    }
}
```

---

## Valor de Returno

### Return simple

```java
public class ReturnSimple {
    
    public static int maximo(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    
    public static String obtenerTipo(int edad) {
        if (edad < 12) {
            return "Niño";
        } else if (edad < 18) {
            return "Adolescente";
        } else {
            return "Adulto";
        }
    }
    
    public static void main(String[] args) {
        int max = maximo(10, 20);
        System.out.println("Máximo: " + max);
        
        String tipo = obtenerTipo(25);
        System.out.println("Tipo: " + tipo);
    }
}
```

### Return temprano (early return)

```java
public class ReturnTemprano {
    
    public static boolean buscar(int[] numeros, int buscar) {
        for (int num : numeros) {
            if (num == buscar) {
                return true;  // Encontrado, salir inmediatamente
            }
        }
        return false;  // No encontrado
    }
    
    public static void main(String[] args) {
        int[] nums = {3, 7, 1, 9, 5};
        
        System.out.println(buscar(nums, 7));   // true
        System.out.println(buscar(nums, 8));   // false
    }
}
```

### Return con void

```java
public class ReturnVoid {
    
    public static void mostrar(String mensaje) {
        if (mensaje == null || mensaje.isEmpty()) {
            System.out.println("Mensaje vacío");
            return;  // Salir del método
        }
        
        System.out.println("Mensaje: " + mensaje);
    }
    
    public static void main(String[] args) {
        mostrar("Hola");
        mostrar("");
        mostrar("Adiós");
    }
}
```

---

## Sobrecarga de Métodos

**Sobrecarga** = Múltiples métodos con el mismo nombre pero diferente parámetros.

```java
public class Sobrecarga {
    
    // Método 1: suma dos enteros
    public static int sumar(int a, int b) {
        System.out.println("int + int");
        return a + b;
    }
    
    // Método 2: suma dos doubles
    public static double sumar(double a, double b) {
        System.out.println("double + double");
        return a + b;
    }
    
    // Método 3: suma tres enteros
    public static int sumar(int a, int b, int c) {
        System.out.println("int + int + int");
        return a + b + c;
    }
    
    // Método 4: concatena dos strings
    public static String sumar(String a, String b) {
        System.out.println("String + String");
        return a + b;
    }
    
    public static void main(String[] args) {
        System.out.println(sumar(5, 3));           // int + int -> 8
        System.out.println(sumar(5.0, 3.0));     // double + double -> 8.0
        System.out.println(sumar(5, 3, 2));       // int + int + int -> 10
        System.out.println(sumar("Hola", " Mundo"));   // String + String -> "Hola Mundo"
    }
}
```

### Reglas para sobrecargar:

1. El nombre debe ser igual
2. Los parámetros deben ser diferentes (tipo o cantidad)
3. El tipo de retorno puede ser diferente

```java
public class SobregargaReglas {
    
    // Error: mismo tipo de parámetros (no hay overload)
    // public static int procesar(int x) { return x; }
    // public static double procesar(int x) { return x; }  // ERROR!
    
    // Diferentes tipos de parámetros (válido)
    public static void procesar(int x) {
        System.out.println("int: " + x);
    }
    
    public static void procesar(double x) {
        System.out.println("double: " + x);
    }
    
    public static void procesar(String x) {
        System.out.println("String: " + x);
    }
    
    public static void main(String[] args) {
        procesar(5);      // llama int
        procesar(5.0);      // llama double
        procesar("Hola");    // llama String
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Calculadora simple

```java
public class Calculadora {
    
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    public static int restar(int a, int b) {
        return a - b;
    }
    
    public static int multiplicar(int a, int b) {
        return a * b;
    }
    
    public static double dividir(int a, int b) {
        if (b == 0) {
            System.out.println("No se puede dividir por cero");
            return 0;
        }
        return (double) a / b;
    }
    
    public static void main(String[] args) {
        System.out.println("Suma: " + sumar(10, 5));
        System.out.println("Resta: " + restar(10, 5));
        System.out.println("Multiplicación: " + multiplicar(10, 5));
        System.out.println("División: " + dividir(10, 5));
    }
}
```

### Ejemplo 2: Validar números

```java
public class Validador {
    
    public static boolean esPositivo(int numero) {
        return numero > 0;
    }
    
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    public static boolean estaEnRango(int numero, int min, int max) {
        return numero >= min && numero <= max;
    }
    
    public static boolean esNumeroValido(int edad) {
        return edad >= 0 && edad <= 150;
    }
    
    public static void main(String[] args) {
        int numero = -5;
        
        System.out.println(esPositivo(numero));  // false
        System.out.println(esPar(numero));      // false
        System.out.println(estaEnRango(numero, 1, 10)); // false
    }
}
```

### Ejemplo 3: Manipular strings

```java
public class ManipuladorString {
    
    public static String convertirMayusculas(String texto) {
        return texto.toUpperCase();
    }
    
    public static String convertirMinusculas(String texto) {
        return texto.toLowerCase();
    }
    
    public static int contarCaracteres(String texto) {
        return texto.length();
    }
    
    public static boolean contiene(String texto, String buscar) {
        return texto.contains(buscar);
    }
    
    public static void main(String[] args) {
        String mensaje = "Hola Mundo";
        
        System.out.println(convertirMayusculas(mensaje));
        System.out.println(convertirMinusculas(mensaje));
        System.out.println(contarCaracteres(mensaje));
        System.out.println(contiene(mensaje, "Mundo"));
    }
}
```

---

## Ejercicios

### Ejercicio 1: Métodos básicos
Crea los siguientes métodos:
- `imprimirHola()` - imprime "Hola"
- `imprimirNombre(String nombre)` - imprime "Hola [nombre]"
- `obtenerEdad()` - retorna 25

### Ejercicio 2: Calculadora
Crea métodos para:
- `sumar(int a, int b)`
- `restar(int a, int b)`
- `multiplicar(int a, int b)`
- `dividir(double a, double b)`

### Ejercicio 3: Métodos con arrays
- `int[] obtenerPares(int cantidad)` - retorna array con números pares
- `int sumarArray(int[] numeros)` - retorna suma de todos
- `int maximoArray(int[] numeros)` - retorna el mayor

### Ejercicio 4: Sobrecarga
Crea 4 versiones de `procesar()`:
- procesar(int)
- procesar(double)
- procesar(String)
- procesar(int, int)

### Ejercicio 5: Área de figuras
Crea métodos para calcular área de:
- Círculo (radio dado)
- Rectángulo (base, altura)
- Triángulo (base, altura)

---

## Resumen

- **Método**: Bloque de código reutilizable
- **Parámetros**: Datos de entrada
- **Return**: Datos de salida
- **Sobrecarga**: Mismo nombre, diferentes parámetros
- **static**: Se llama sin crear objeto

---

## Siguiente Tema

En el siguiente tema harás **[Ejercicios de Práctica](../06-ejercicios/README.md)** para reforzar todo lo aprendido.