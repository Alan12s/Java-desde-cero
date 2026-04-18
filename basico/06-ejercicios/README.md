# Ejercicios de Práctica - Nivel Básico

## Índice
1. [Ejercicios de Variables y Tipos](#ejercicios-de-variables-y-tipos)
2. [Ejercicios de Operadores](#ejercicios-de-operadores)
3. [Ejercicios de Condicionales](#ejercicios-de-condicionales)
4. [Ejercicios de Ciclos](#ejercicios-de-ciclos)
5. [Ejercicios de Funciones](#ejercicios-de-funciones)

---

## Ejercicios de Variables y Tipos

### Ejercicio 1: Declarar variables
Declara las siguientes variables con el tipo correcto:

1. Tu edad (número entero)
2. Tu nombre completo (texto)
3. Si tienes licencia de conducir (verdadero/falso)
4. Tu peso en kg (número decimal)
5. Tu inicial (carácter único)

```java
// SOLUCIÓN:
public class Ejercicio01 {
    public static void main(String[] args) {
        int edad = 25;
        String nombre = "Juan Pérez";
        boolean tieneLicencia = true;
        double peso = 70.5;
        char inicial = 'J';
        
        System.out.println("Edad: " + edad);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tiene licencia: " + tieneLicencia);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Inicial: " + inicial);
    }
}
```

### Ejercicio 2: Área de un círculo
Crea un programa que calcule el área de un círculo dados su radio.
- Fórmula: área = π × radio²
- Usa radio = 5.0

```java
// SOLUCIÓN:
public class Ejercicio02 {
    public static void main(String[] args) {
        double radio = 5.0;
        double area = Math.PI * radio * radio;
        System.out.println("Área del círculo: " + area);
    }
}
```

### Ejercicio 3: Conversión de tipos
Dado un double con valor 9.7:
1. Conviértelo a int
2. Conviértelo a String
3. Imprime los tres valores

```java
// SOLUCIÓN:
public class Ejercicio03 {
    public static void main(String[] args) {
        double original = 9.7;
        int aInt = (int) original;
        String aString = Double.toString(original);
        
        System.out.println("double: " + original);
        System.out.println("int: " + aInt);
        System.out.println("String: " + aString);
    }
}
```

### Ejercicio 4: Información de un producto
Crea un programa que almacene y muestre:
- Nombre del producto
- Precio
- Cantidad en stock
- Disponible para venta

```java
// SOLUCIÓN:
public class Ejercicio04 {
    public static void main(String[] args) {
        String nombre = "Laptop";
        double precio = 999.99;
        int cantidad = 10;
        boolean disponible = true;
        
        System.out.println("El producto " + nombre + " cuesta $" + precio + 
                      " y hay " + cantidad + " unidades disponibles");
    }
}
```

### Ejercicio 5: Calcula tu IMC
El Índice de Masa Corporal se calcula así:
- IMC = peso / (altura)²
- peso en kg, altura en metros

Usa tus propios datos y muestra el resultado.

---

## Ejercicios de Operadores

### Ejercicio 1: Calculadora básica
Dados dos números: a = 15, b = 4
Calcula y muestra:
- Suma
- Resta
- Multiplicación
- División
- Módulo

```java
// SOLUCIÓN:
public class EjercicioOperadores01 {
    public static void main(String[] args) {
        int a = 15;
        int b = 4;
        
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
    }
}
```

### Ejercicio 2: Comparaciones
Crea variables x = 15, y = 20
Imprime resultados de:
- x es mayor que y
- x es menor que y
- x e y son iguales

```java
// SOLUCIÓN:
public class EjercicioOperadores02 {
    public static void main(String[] args) {
        int x = 15;
        int y = 20;
        
        System.out.println("x > y: " + (x > y));
        System.out.println("x < y: " + (x < y));
        System.out.println("x == y: " + (x == y));
    }
}
```

### Ejercicio 3: Lógica de descuento
Un cliente aplica descuento si:
- Es miembro (tieneMembresia = true) Y
- El compra es mayor a $100 (compra = 150)

Determina si aplica el descuento.

```java
// SOLUCIÓN:
public class EjercicioOperadores03 {
    public static void main(String[] args) {
        boolean tieneMembresia = true;
        double compra = 150;
        
        boolean aplicaDescuento = tieneMembresia && compra > 100;
        System.out.println("Aplica descuento: " + aplicaDescuento);
    }
}
```

### Ejercicio 4: Incremento
Calcula el valor final de a después de:
```java
int a = 5;
a++;
++a;
a--;
--a;
a += 3;
```

### Ejercicio 5: Expresión compleja
Evalúa: `5 + 3 * 2 - 8 / 4 + 2`
Recuerda la precedencia de operadores.

---

## Ejercicios de Condicionales

### Ejercicio 1: Positivo/Negativo/Cero
Escribe un programa que determine si un número es positivo, negativo o cero.

```java
// SOLUCIÓN:
public class EjercicioCondicional01 {
    public static void main(String[] args) {
        int numero = -3;
        
        if (numero > 0) {
            System.out.println("Positivo");
        } else if (numero < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Cero");
        }
    }
}
```

### Ejercicio 2: Mayor de tres números
Encontrar el mayor de tres números.

```java
// SOLUCIÓN:
public class EjercicioCondicional02 {
    public static void main(String[] args) {
        int a = 10, b = 25, c = 15;
        int mayor;
        
        if (a > b && a > c) {
            mayor = a;
        } else if (b > c) {
            mayor = b;
        } else {
            mayor = c;
        }
        
        System.out.println("Mayor: " + mayor);
    }
}
```

### Ejercicio 3: Año bisiesto
Un año es bisiesto si:
- Es divisible por 4 Y NO por 100, O
- Es divisible por 400

Determina si 2024 y 2023 son bisiestos.

```java
// SOLUCIÓN:
public class EjercicioCondicional03 {
    public static void main(String[] args) {
        int anio = 2024;
        
        boolean esBisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
        System.out.println(anio + " es bisiesto: " + esBisiesto);
    }
}
```

### Ejercicio 4: Calculadora simple
Crea una calculadora con switch.

```java
// SOLUCIÓN:
public classEjercicioCondicional04 {
    public static void main(String[] args) {
        int opcion = 1;
        int a = 10, b = 5;
        
        switch (opcion) {
            case 1:
                System.out.println("Suma: " + (a + b));
                break;
            case 2:
                System.out.println("Resta: " + (a - b));
                break;
            case 3:
                System.out.println("Multiplicación: " + (a * b));
                break;
            case 4:
                System.out.println("División: " + (a / b));
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}
```

### Ejercicio 5: Descuento por cantidad
- 0-10 unidades: sin descuento
- 11-30: 10% descuento
- 31-50: 20% descuento
- Más de 50: 30% descuento

Calcula el precio final para 25 unidades a $10 cada una.

---

## Ejercicios de Ciclos

### Ejercicio 1: Números del 1 al 100
Imprime los números del 1 al 100 usando un ciclo for.

```java
// SOLUCIÓN:
public class EjercicioCiclo01 {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(i);
        }
    }
}
```

### Ejercicio 2: Números pares
Imprime los números pares del 2 al 20.

```java
// SOLUCIÓN:
public class EjercicioCiclo02 {
    public static void main(String[] args) {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}
```

### Ejercicio 3: Sumar hasta límite
Pide números y súmalos hasta que la suma llegue a 100 o más.

```java
// SOLUCIÓN:
public class EjercicioCiclo03 {
    public static void main(String[] args) {
        int suma = 0;
        int numero = 1;
        
        while (suma < 100) {
            suma += numero;
            numero++;
        }
        
        System.out.println("La suma llegó a: " + suma);
    }
}
```

### Ejercicio 4: Tabla de multiplicar
Crea la tabla de multiplicar del 7 (7x1 a 7x12).

```java
// SOLUCIÓN:
public class EjercicioCiclo04 {
    public static void main(String[] args) {
        for (int i = 1; i <= 12; i++) {
            System.out.println("7 x " + i + " = " + (7 * i));
        }
    }
}
```

### Ejercicio 5: Factorial
Calcula el factorial de 5 (5! = 120).

```java
// SOLUCIÓN:
public class EjercicioCiclo05 {
    public static void main(String[] args) {
        int factorial = 1;
        
        for (int i = 1; i <= 5; i++) {
            factorial *= i;
        }
        
        System.out.println("5! = " + factorial);
    }
}
```

### Ejercicio 6: Fibonacci
Imprime los primeros 10 números de Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34

---

## Ejercicios de Funciones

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

## Soluciones

Las soluciones están en los archivos .java de cada ejercicio.

---

## Siguiente Tema

En el siguiente tema harás el **[Proyecto Pequeño: Calculadora](../07-proyecto-pequeno/README.md)** que aplica todos los conceptos aprendidos.