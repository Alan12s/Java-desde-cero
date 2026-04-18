# Manejo de Excepciones en Java

## Índice
1. [¿Qué son las Excepciones?](#qué-son-las-excepciones)
2. [Tipos de Excepciones](#tipos-de-excepciones)
3. [Bloque try-catch](#bloque-try-catch)
4. [Bloque finally](#bloque-finally)
5. [Lanzar Excepciones](#lanzar-excepciones)
6. [Crear Excepciones Personalizadas](#crear-excepciones-personalizadas)
7. [Ejemplos Prácticos](#ejemplos-prácticos)
8. [Ejercicios](#ejercicios)

---

## ¿Qué son las Excepciones?

Una **excepción** es un evento que interrumpe el flujo normal del programa. Ocurre cuando algo sale mal (división por cero, archivo no encontrado, etc.).

```
┌─────────────────────────────────────────────────────┐
│               EXCEPCIONES                          │
├─────────────────────────────────────────────────────┤
│                                                     │
│  ERROR: Algo salió muy mal                          │
│  EJEMPLOS:                                         │
│    - Dividir por cero                              │
│    - Archivo no encontrato                           │
│    - Índice fuera de rango                         │
│    - Objeto nulo                                  │
│                                                     │
│  MANEJO: try-catch                                │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Tipos de Excepciones

### Jerarquía de excepciones

```
Throwable
    ├── Error (errores del sistema)
    │   └── OutOfMemoryError
    │   └── StackOverflowError
    │
    └── Exception (excepciones del programa)
        ├── RuntimeException (no verificadas)
        │   ├── NullPointerException
        │   ├── ArithmeticException
        │   ├── ArrayIndexOutOfBoundsException
        │   └── IllegalArgumentException
        │
        └── IOException (verificadas)
            ├── FileNotFoundException
            └── EOFException
```

### Checked vs Unchecked

| Tipo | Descripción | Deben manejarse |
|------|------------|---------------|
| **Checked** | IOException | Sí, obligatoriamente |
| **Unchecked** | RuntimeException | No obligatoriamente |

```java
public class TiposExcepciones {
    
    public static void main(String[] args) {
        
        // ========================================
        // NullPointerException (Unchecked)
        // ========================================
        
        String texto = null;
        // System.out.println(texto.length());  // NullPointerException!
        
        // ========================================
        // ArithmeticException (Unchecked)
        // ========================================
        
        int x = 10 / 0;  // ArithmeticException!
        
        // ========================================
        // ArrayIndexOutOfBoundsException (Unchecked)
        // ========================================
        
        int[] numeros = {1, 2, 3};
        // System.out.println(numeros[10]);  // ArrayIndexOutOfBoundsException!
        
        // ========================================
        // NumberFormatException (Unchecked)
        // ========================================
        
        int num = Integer.parseInt("abc");  // NumberFormatException!
    }
}
```

---

## Bloque try-catch

Maneja excepciones evitando que el programa se detenga.

### Sintaxis

```java
try {
    // Código que puede lanzar excepción
} catch (TipoExcepcion e) {
    // Qué hacer si ocurre la excepción
} finally {
    // Código que siempre se ejecuta
}
```

### Ejemplos

```java
public class TryCatchBasico {
    
    public static void main(String[] args) {
        
        // ========================================
        // try-catch simple
        // ========================================
        
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero");
            System.out.println("Detalle: " + e.getMessage());
        }
        
        System.out.println("El programa continúa...");
        
        // ========================================
        // try-catch con múltiples catch
        // ========================================
        
        String[] nombres = {"Juan", "María"};
        
        try {
            System.out.println(nombres[5]);  // Índice fuera de rango
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de rango");
        } catch (NullPointerException e) {
            System.out.println("Error: Objeto nulo");
        }
        
        // ========================================
        // try-catch genérico (catch todo)
        // ========================================
        
        try {
            int num = Integer.parseInt("xyz");
        } catch (Exception e) {
            System.out.println("Error: " + e.getClass().getName());
        }
        
        // ========================================
        //捕获 y re-lanzar
        // ========================================
        
        try {
            procesarDatos(null);
        } catch (NullPointerException e) {
            System.out.println("Capturado: " + e.getMessage());
            //throw e;  // Re-lanzar si es necesario
        }
    }
    
    public static void procesarDatos(String texto) {
        // Método que puede lanzar excepción
    }
}
```

### Métodos útiles de Exception

```java
public class MetodosExcepcion {
    
    public static void main(String[] args) {
        
        try {
            int x = 10 / 0;
        } catch (Exception e) {
            // getMessage() - mensaje breve
            System.out.println("Mensaje: " + e.getMessage());
            
            // getClass() - tipo de excepción
            System.out.println("Tipo: " + e.getClass().getName());
            
            // printStackTrace() - rastrear el error
            e.printStackTrace();
            
            // toString() - representación
            System.out.println("toString: " + e.toString());
        }
    }
}
```

---

## Bloque finally

Código que **siempre** se ejecuta, haya o no excepción.

```java
public class BloqueFinally {
    
    public static void main(String[] args) {
        
        // ========================================
        // finally - siempre se ejecuta
        // ========================================
        
        try {
            int resultado = 10 / 2;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Este código siempre se ejecuta");
        }
        
        System.out.println();
        
        // ========================================
        // finally sin catch
        // ========================================
        
        try {
            System.out.println("Intentando...");
        } finally {
            System.out.println("Finally ejecuta también");
        }
        
        // ========================================
        // Uso práctico: cerrar recursos
        // ========================================
        
        System.out.println("\n=== CERRAR RECURSOS ===");
        
        try {
            abrirRecurso();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            cerrarRecurso();  // Siempre cierra
        }
    }
    
    public static void abrirRecurso() {
        System.out.println("Abriendo recurso...");
    }
    
    public static void cerrarRecurso() {
        System.out.println("Cerrando recurso...");
    }
}
```

---

## Lanzar Excepciones

### throw vs throws

- **throw**: Lanzar una excepción manualmente
- **throws**: Declarar que un método puede lanzar excepciones

```java
public class LanzarExcepciones {
    
    // ========================================
    // throw - lanzar excepción manualmente
    // ========================================
    
    public static void main(String[] args) {
        
        // throw - lanzar una excepción
        // throw new RuntimeException("Error personalizado");
        
        // Ejemplo práctico
        int edad = -5;
        
        try {
            validarEdad(edad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ========================================
    // throws - declarar excepciones
    // ========================================
    
    public static void dividir(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        System.out.println(a / b);
    }
    
    public static void validarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        System.out.println("Edad válida: " + edad);
    }
}
```

### throws en la firma del método

```java
public class throwsEnMetodo {
    
    // Este método puede lanzar IOException
    public static void leerArchivo(String archivo) throws java.io.IOException {
        java.io.FileReader reader = new java.io.FileReader(archivo);
        reader.close();
    }
    
    public static void main(String[] args) {
        
        try {
            leerArchivo("archivo.txt");
        } catch (java.io.IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}
```

---

## Crear Excepciones Personalizadas

```java
/**
 * Excepción personalizada para edad inválida
 */
public class EdadInvalidaException extends RuntimeException {
    
    public EdadInvalidaException() {
        super("Edad inválida");
    }
    
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}

/**
 * Excepción personalizada para cuenta bancaria
 */
public class SaldoInsuficienteException extends Exception {
    
    private double saldo;
    private double disponible;
    
    public SaldoInsuficienteException(double saldo, double disponible) {
        super("Saldo insuficiente");
        this.saldo = saldo;
        this.disponible = disponible;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public double getDisponible() {
        return disponible;
    }
}

/**
 * Uso de excepciones personalizadas
 */
public class UsoExcepcionesPersonalizadas {
    
    public static void main(String[] args) {
        
        // Usar excepción personalizada
        int edad = -5;
        
        try {
            if (edad < 0) {
                throw new EdadInvalidaException("La edad no puede ser negativa: " + edad);
            }
            System.out.println("Edad: " + edad);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Calculadora con manejo de errores

```java
public class CalculadoraSegura {
    
    public static void main(String[] args) {
        
        int[] numeros = {10, 5, 0};
        
        for (int i = 0; i < numeros.length; i++) {
            try {
                int resultado = 10 / numeros[i];
                System.out.println("10 / " + numeros[i] + " = " + resultado);
            } catch (ArithmeticException e) {
                System.out.println("Error en índice " + i + ": " + e.getMessage());
            }
        }
        
        System.out.println("Programa terminado");
    }
}
```

### Ejemplo 2: Validar entrada de usuario

```java
public class ValidarEntrada {
    
    public static void main(String[] args) {
        
        String[] entradas = {"25", "abc", "100", "xyz"};
        
        for (String entrada : entradas) {
            try {
                int numero = Integer.parseInt(entrada);
                System.out.println("Número válido: " + numero);
            } catch (NumberFormatException e) {
                System.out.println("'" + entrada + "' no es un número válido");
            }
        }
    }
}
```

### Ejemplo 3: Array con bounds checking

```java
public class ArraySeguro {
    
    public static void main(String[] args) {
        
        String[] nombres = {"Juan", "María", "Pedro"};
        
        // Acceder de forma segura
        System.out.println(obtenerNombre(nombres, 0));
        System.out.println(obtenerNombre(nombres, 5));
    }
    
    public static String obtenerNombre(String[] array, int indice) {
        try {
            return array[indice];
        } catch (ArrayIndexOutOfBoundsException e) {
            return "Índice fuera de rango";
        }
    }
}
```

---

## Ejercicios

### Ejercicio 1: División segura
Crea un método que divida dos números y maneje la división por cero.

### Ejercicio 2: Calculadora con excepciones
Mejora la calculadora para manejar errores.

### Ejercicio 3: Índice de array seguro
Crea un método para acceder a arrays sin risco de excepción.

### Ejercicio 4: Excepción personalizada
Crea una excepción para validación de contraseña.

### Ejercicio 5: Banco con excepciones
Crea un sistema que lance excepciones personalizadas para:
- Saldo insuficiente
- Cuenta bloqueada
- Monto inválido

---

## Resumen

- **try-catch**: Manejar excepciones
- **finally**: Código que siempre ejecuta
- **throw**: Lanzar excepción manualmente
- **throws**: Declarar excepciones en firma
- **Excepciones personalizadas**: Crear nuestras propias excepciones

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Colecciones](../04-colecciones/README.md)**.