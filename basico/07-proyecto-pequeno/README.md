# Proyecto Pequeño: Calculadora en Consola

## Índice
1. [Descripción del Proyecto](#descripción-del-proyecto)
2. [Requisitos](#requisitos)
3. [Diseño del Programa](#diseño-del-programa)
4. [Código Fuente](#código-fuente)
5. [Cómo Ejecutar](#cómo-ejecutar)
6. [Ejemplos de Ejecución](#ejemplos-de-ejecución)
7. [Mejoras Opcionales](#mejoras-opcionales)

---

## Descripción del Proyecto

El **Proyecto Pequeño** es una calculadora interactiva en consola que realiza operaciones aritméticas básicas. Este proyecto integra todos los conceptos aprendidos en el nivel básico:

- Variables y tipos de datos
- Operadores
- Condicionales (if-else, switch)
- Ciclos (while, for)
- Funciones/Métodos

### Funcionalidades

La calculadora puede:
1. Sumar dos números
2. Restar dos números
3. Multiplicar dos números
4. Dividir dos números
5. Calcular el residuo (módulo)
6. Salir del programa

---

## Requisitos

### Conocimientos necesarios
- Variables y tipos de datos primitivos
- Operadores aritméticos
- Condicionales if-else
- Condicional switch
- Ciclos while
- Funciones estáticas
- Scanner para entrada del usuario

### Herramientas
- Java Development Kit (JDK) 8 o superior
- Un IDE (IntelliJ, Eclipse) o编辑器 de texto
- Línea de comandos

---

## Diseño del Programa

### Estructura del Menú

```
========================================
       CALCULADORA SIMPLE
========================================
1. Sumar
2. Restar
3. Multiplicar
4. Dividir
5. Módulo
6. Salir
========================================
```

### Flujo del Programa

```
┌─────────────────────────────────────┐
│         INICIO DEL PROGRAMA          │
└─────────────────────────────────────┘
                │
                ▼
┌─────────────────────────────────────┐
│     MOSTRAR MENÚ PRINCIPAL           │
└─────────────────────────────────────┘
                │
                ▼
┌─────────────────────────────────────┐
│     LEER OPCIÓN DEL USUARIO         │
└─────────────────────────────────────┘
                │
                ▼
    ┌───────────┴───────────┐
    │                     │
    ▼                     ▼
┌────────┐          ┌────────┐
│ op=6? │          │ op≠6?  │
└────────┘          └────────┘
    │              │
    ▼              ▼
┌───────┐    ┌─────────────────────┐
│ SALIR │    │ PROCESAR OPCIÓN   │
└───────┘    └─────────────────────┘
    │              │
    ▼              ▼
┌─────────────────────────────────────┐
│        CONTINUAR? (bucle while)     │
└─────────────────────────────────────┘
```

---

## Código Fuente

### Calculadora.java

```java
import java.util.Scanner;

/**
 * Calculadora Simple - Proyecto Pequeño
 * 
 * Una calculadora interactiva en consola que realiza
 * operaciones aritméticas básicas.
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Calculadora {
    
    // Scanner para leer entrada del usuario
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Método principal - punto de entrada del programa
     */
    public static void main(String[] args) {
        
        boolean continuar = true;
        
        // Bucle principal - continúa hasta que el usuario elija salir
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            // Procesar la opción elegida
            if (opcion == 6) {
                // Salir del programa
                continuar = false;
                System.out.println("¡Gracias por usar la calculadora!");
            } else {
                // Ejecutar la operación
                procesarOpcion(opcion);
            }
        }
    }
    
    /**
     * Muestra el menú de opciones
     */
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("       CALCULADORA SIMPLE");
        System.out.println("========================================");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Módulo");
        System.out.println("6. Salir");
        System.out.println("========================================");
        System.out.print("Elige una opción: ");
    }
    
    /**
     * Lee la opción del usuario
     * @return La opción seleccionada
     */
    public static int leerOpcion() {
        int opcion = scanner.nextInt();
        
        // Validar que la opción sea válida
        while (opcion < 1 || opcion > 6) {
            System.out.print("Opción inválida. Elige entre 1-6: ");
            opcion = scanner.nextInt();
        }
        
        return opcion;
    }
    
    /**
     * Procesa la opción seleccionada
     * @param opcion La opción del menú
     */
    public static void procesarOpcion(int opcion) {
        
        switch (opcion) {
            case 1:
                realizarSuma();
                break;
            case 2:
                realizarResta();
                break;
            case 3:
                realizarMultiplicacion();
                break;
            case 4:
                realizarDivision();
                break;
            case 5:
                realizarModulo();
                break;
            default:
                System.out.println("Opción no válida");
        }
    }
    
    /**
     * Solicita dos números al usuario y los suma
     */
    public static void realizarSuma() {
        System.out.println("\n--- SUMAR ---");
        
        int[] numeros = leerDosNumeros();
        int resultado = numeros[0] + numeros[1];
        
        System.out.println("Resultado: " + numeros[0] + " + " + numeros[1] + " = " + resultado);
    }
    
    /**
     * Solicita dos números al usuario y los resta
     */
    public static void realizarResta() {
        System.out.println("\n--- RESTAR ---");
        
        int[] numeros = leerDosNumeros();
        int resultado = numeros[0] - numeros[1];
        
        System.out.println("Resultado: " + numeros[0] + " - " + numeros[1] + " = " + resultado);
    }
    
    /**
     * Solicita dos números al usuario y los multiplica
     */
    public static void realizarMultiplicacion() {
        System.out.println("\n--- MULTIPLICAR ---");
        
        int[] numeros = leerDosNumeros();
        int resultado = numeros[0] * numeros[1];
        
        System.out.println("Resultado: " + numeros[0] + " x " + numeros[1] + " = " + resultado);
    }
    
    /**
     * Solicita dos números al usuario y los divide
     * Maneja el caso de división por cero
     */
    public static void realizarDivision() {
        System.out.println("\n--- DIVIDIR ---");
        
        int[] numeros = leerDosNumeros();
        
        // Verificar división por cero
        if (numeros[1] == 0) {
            System.out.println("Error: No se puede dividir por cero");
            return;
        }
        
        // Usar double para obtener decimales
        double resultado = (double) numeros[0] / numeros[1];
        
        System.out.println("Resultado: " + numeros[0] + " / " + numeros[1] + " = " + resultado);
    }
    
    /**
     * Solicita dos números y calcula el módulo
     */
    public static void realizarModulo() {
        System.out.println("\n--- MÓDULO ---");
        
        int[] numeros = leerDosNumeros();
        
        // Verificar división por cero
        if (numeros[1] == 0) {
            System.out.println("Error: No se puede calcular módulo con divisor cero");
            return;
        }
        
        int resultado = numeros[0] % numeros[1];
        
        System.out.println("Resultado: " + numeros[0] + " % " + numeros[1] + " = " + resultado);
    }
    
    /**
     * Lee dos números del usuario
     * @return Array con los dos números
     */
    public static int[] leerDosNumeros() {
        System.out.print("Ingresa el primer número: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingresa el segundo número: ");
        int num2 = scanner.nextInt();
        
        return new int[] {num1, num2};
    }
}
```

---

## Cómo Ejecutar

### Desde línea de comandos

1. **Compilar** el programa:
   ```bash
   javac Calculadora.java
   ```

2. **Ejecutar** el programa:
   ```bash
   java Calculadora
   ```

### Desde IntelliJ IDEA

1. Crear un nuevo proyecto Java
2. Crear un archivo llamado `Calculadora.java`
3. Copiar el código
4. Ejecutar con Shift + F10

### Desde Eclipse

1. Crear un nuevo proyecto Java
2. Crear una clase llamada `Calculadora`
3. Copiar el código
4. Ejecutar con Run > Run

---

## Ejemplos de Ejecución

### Ejemplo 1: Sumar

```
========================================
       CALCULADORA SIMPLE
========================================
1. Sumar
2. Restar
3. Multiplicar
4. Dividir
5. Módulo
6. Salir
========================================
Elige una opción: 1

--- SUMAR ---
Ingresa el primer número: 10
Ingresa el segundo número: 5
Resultado: 10 + 5 = 15
```

### Ejemplo 2: Dividir

```
Elige una opción: 4

--- DIVIDIR ---
Ingresa el primer número: 20
Ingresa el segundo número: 4
Resultado: 20 / 4 = 5.0
```

### Ejemplo 3: División por cero

```
Elige una opción: 4

--- DIVIDIR ---
Ingresa el primer número: 10
Ingresa el segundo número: 0
Error: No se puede dividir por cero
```

### Ejemplo 4: Salir

```
Elige una opción: 6
¡Gracias por usar la calculadora!
```

---

## Mejoras Opcionales

### Mejora 1: Más operaciones
Agregar más operaciones como:
- Potencia: `Math.pow(a, b)`
- Raíz cuadrada: `Math.sqrt(a)`
- Factorial

### Mejora 2: Validación de entrada
Manejar cuando el usuario ingresa texto en lugar de números.

### Mejora 3: Historia de operaciones
Guardar y mostrar el historial de operaciones realizadas.

### Mejora 4: Menú con colores
Agregar colores a la consola usando códigos ANSI.

### Mejora 5: Calculadora científica
Agregar funciones trigonométricas, logaritmos, etc.

---

## Código Completo (Versión con mejoras)

```java
import java.util.Scanner;

/**
 * Calculadora Simple - Versión Mejorada
 * 
 * @author Curso Java
 * @version 2.0
 */
public class CalculadoraMejorada {
    
    private static Scanner scanner = new Scanner(System.in);
    private static boolean continuar = true;
    
    public static void main(String[] args) {
        
        System.out.println("¡Bienvenido a la Calculadora!");
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            if (opcion == 7) {
                continuar = false;
                System.out.println("¡Hasta luego!");
            } else {
                procesarOpcion(opcion);
            }
        }
    }
    
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("       CALCULADORA v2.0");
        System.out.println("========================================");
        System.out.println("1. Sumar (+)");
        System.out.println("2. Restar (-)");
        System.out.println("3. Multiplicar (x)");
        System.out.println("4. Dividir (÷)");
        System.out.println("5. Módulo (%)");
        System.out.println("6. Potencia (^)");
        System.out.println("7. Salir");
        System.out.println("========================================");
        System.out.print("Elige una opción: ");
    }
    
    public static int leerOpcion() {
        try {
            int opcion = scanner.nextInt();
            return opcion;
        } catch (Exception e) {
            scanner.nextLine(); // Limpiar el buffer
            return 0;
        }
    }
    
    public static void procesarOpcion(int opcion) {
        
        if (opcion < 1 || opcion > 7) {
            System.out.println("Opción inválida. Intenta de nuevo.");
            return;
        }
        
        if (opcion == 7) return;
        
        double[] nums = leerNumeros();
        double resultado = 0;
        String operacion = "";
        
        switch (opcion) {
            case 1:
                resultado = nums[0] + nums[1];
                operacion = " + ";
                break;
            case 2:
                resultado = nums[0] - nums[1];
                operacion = " - ";
                break;
            case 3:
                resultado = nums[0] * nums[1];
                operacion = " x ";
                break;
            case 4:
                if (nums[1] == 0) {
                    System.out.println("Error: No se puede dividir por cero");
                    return;
                }
                resultado = nums[0] / nums[1];
                operacion = " / ";
                break;
            case 5:
                if (nums[1] == 0) {
                    System.out.println("Error: Módulo con divisor cero");
                    return;
                }
                resultado = nums[0] % nums[1];
                operacion = " % ";
                break;
            case 6:
                resultado = Math.pow(nums[0], nums[1]);
                operacion = " ^ ";
                break;
        }
        
        System.out.println("Resultado: " + (int)nums[0] + operacion + (int)nums[1] + " = " + resultado);
    }
    
    public static double[] leerNumeros() {
        System.out.print("Primer número: ");
        double n1 = scanner.nextDouble();
        
        System.out.print("Segundo número: ");
        double n2 = scanner.nextDouble();
        
        return new double[] {n1, n2};
    }
}
```

---

## Resumen

Este proyecto integra:
- **Variables**: Para almacenar números y opciones
- **Operadores**: Aritméticos (+, -, *, /, %)
- **Condicionales**: switch para el menú, if para división por cero
- **Ciclos**: while para el menú principal
- **Funciones**: Métodos para cada operación

---

## Siguiente Nivel

¡Felicitaciones por completar el nivel básico! Ahora puedes continuar con el **[Nivel Intermedio](../intermedio/README.md)**.

En el nivel intermedio aprenderás:
- Programación Orientada a Objetos (POO)
- Clases y Objetos
- Herencia y Polimorfismo
- Colecciones
- Manejo de archivos
- Excepciones