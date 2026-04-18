# Ciclos (Bucles) en Java

## Índice
1. [¿Qué son los Ciclos?](#qué-son-los-ciclos)
2. [Ciclo for](#ciclo-for)
3. [Ciclo while](#ciclo-while)
4. [Ciclo do-while](#ciclo-do-while)
5. [Controlar Ciclos: break y continue](#controlar-ciclos-break-y-continue)
6. [Ciclos Anidados](#ciclos-anidados)
7. [Ejemplos Prácticos](#ejemplos-prácticos)
8. [Ejercicios](#ejercicios)

---

## ¿Qué son los Ciclos?

Los **ciclos** (también llamados bucles o loops) permiten ejecutar un bloque de código múltiples veces. Son esenciales para:
- Recorrer listas de datos
- Repetir tareas
- Procesar información

```
┌─────────────────────────────────────────────────────┐
│                  CICLOS                            │
├─────────────────────────────────────────────────────┤
│  for:    Cuando conocemos las iteraciones            │
│  while:   Cuando no sabemos cuántas veces          │
│  do-while:Cuando necesitamos al menos 1 iteración│
└─────────────────────────────────────────────────────┘
```

---

## Ciclo for

Se usa cuando **sabemos cuántas veces** queremos repetir el código.

### Sintaxis

```java
for (inicialización; condición; incremento/actualización) {
    // código a repetir
}
```

### Partes del for

1. **Inicialización**: Se ejecuta una vez al principio (variable contador)
2. **Condición**: Se evalúa antes de cada iteración (si es true, continúa)
3. **Incremento**: Se ejecuta después de cada iteración

```
┌─────────────────────────────────────────────────────┐
│  for (int i = 0; i < 5; i++)                       │
│         │     │      │                               │
│         │     │      └── Incremento                  │
│         │     └────────── Condición                │
│         └────────────── Inicialización             │
└─────────────────────────────────────────────────────┘
```

### Ejemplos

```java
public class CicloFor {
    public static void main(String[] args) {
        
        // ========================================
        // FOR BÁSICO: Contar de 1 a 5
        // ========================================
        
        System.out.println("=== CONTAR 1 A 5 ===");
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteración: " + i);
        }
        
        // Explicación paso a paso:
        // 1. i = 1, ¿1 <= 5? Sí → imprime 1 → i++ → i = 2
        // 2. i = 2, ¿2 <= 5? Sí → imprime 2 → i++ → i = 3
        // 3. i = 3, ¿3 <= 5? Sí → imprime 3 → i++ → i = 4
        // 4. i = 4, ¿4 <= 5? Sí → imprime 4 → i++ → i = 5
        // 5. i = 5, ¿5 <= 5? Sí → imprime 5 → i++ → i = 6
        // 6. i = 6, ¿6 <= 5? No → Sale del ciclo
        
        System.out.println();
        
        // ========================================
        // FOR INVERSO: Contar de 5 a 1
        // ========================================
        
        System.out.println("=== CONTAR DE 5 A 1 ===");
        
        for (int i = 5; i >= 1; i--) {
            System.out.println("Iteración: " + i);
        }
        
        System.out.println();
        
        // ========================================
        // FOR DE 2 EN 2
        // ========================================
        
        System.out.println("=== PARES HASTA 10 ===");
        
        for (int i = 2; i <= 10; i += 2) {
            System.out.println(i);
        }
        
        System.out.println();
        
        // ========================================
        // FOR CON CONDICIÓN
        // ========================================
        
        System.out.println("=== MÚLTIPLOS DE 3 ===");
        
        int limite = 20;
        
        for (int i = 3; i <= limite; i += 3) {
            System.out.println(i);
        }
    }
}
```

### Variaciones del for

```java
public class VariacionesFor {
    public static void main(String[] args) {
        
        // ========================================
        // VARIABLE EXTERNA AL FOR
        // ========================================
        
        int i;  // variable declarada fuera
        
        for (i = 1; i <= 3; i++) {
            System.out.println("i = " + i);
        }
        // Podemos usar 'i' aquí fuera
        
        System.out.println();
        
        // ========================================
        // FOR SIN UNA O MÁS PARTES
        // ========================================
        
        int j = 1;
        
        for (; j <= 3;) {  // vacío, pero funciona
            System.out.println("j = " + j);
            j++;
        }
        
        System.out.println();
        
        // ========================================
        // FOR INFINO (no recomendado)
        // ========================================
        
        // for (;;) { }  // infinito, sin stop
        
        // ========================================
        // FOR CON MÚLTIPLES VARIABLES
        // ========================================
        
        for (int a = 1, b = 5; a <= 5; a++, b--) {
            System.out.println("a = " + a + ", b = " + b);
        }
    }
}
```

---

## Ciclo while

Se usa quando **no sabemos cuántas veces** se repetirá, pero sabemos la condición.

### Sintaxis

```java
while (condición) {
    // código a repetir
}
```

**Importante**: La condición debe volverse false en algún momento, o será un ciclo infinito.

### Ejemplos

```java
public class CicloWhile {
    public static void main(String[] args) {
        
        // ========================================
        // WHILE BÁSICO
        // ========================================
        
        System.out.println("=== WHILE: Contar hasta 5 ===");
        
        int contador = 1;
        
        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++;  // ¡Importante! Sin esto, nunca termina
        }
        
        System.out.println();
        
        // ========================================
        // WHILE CON INPUT DEL USUARIO (simulado)
        // ========================================
        
        System.out.println("=== REPETIR HASTA CONDICIÓN ===");
        
        int opcion = 1;
        
        while (opcion != 0) {
            System.out.println("Opción: " + opcion);
            opcion--;
            // Simulación: cuando llega a 0, sale
        }
        
        System.out.println("Fin del ciclo");
        
        System.out.println();
        
        // ========================================
        // WHILE PARA BUSCAR
        // ========================================
        
        System.out.println("=== BUSCAR HASTA ENCONTRAR ===");
        
        int[] numeros = {3, 7, 2, 9, 5};
        int buscar = 9;
        boolean encontrado = false;
        int indice = 0;
        
        while (indice < numeros.length && !encontrado) {
            if (numeros[indice] == buscar) {
                encontrado = true;
                System.out.println("¡Encontrado! Índice: " + indice);
            }
            indice++;
        }
        
        if (!encontrado) {
            System.out.println("No encontrado");
        }
    }
}
```

---

## Ciclo do-while

Se diferencia del while en que **siempre ejecuta al menos una vez**, porque la condición se evalúa al final.

### Sintaxis

```java
do {
    // código a ejecutar
} while (condición);
```

### Ejemplos

```java
public class CicloDoWhile {
    public static void main(String[] args) {
        
        // ========================================
        // DO-WHILE BÁSICO
        // ========================================
        
        System.out.println("=== DO-WHILE ===");
        
        int contador = 1;
        
        do {
            System.out.println("Contador: " + contador);
            contador++;
        } while (contador <= 5);
        
        System.out.println();
        
        // ========================================
        // DIFERENCIA: WHILE vs DO-WHILE
        // ========================================
        
        System.out.println("=== WHILE (no ejecuta si false) ===");
        
        int x = 10;
        
        while (x < 5) {
            System.out.println("WHILE: x = " + x);
            x++;
        }
        // No imprime nada, porque x < 5 es false al principio
        
        System.out.println();
        
        System.out.println("=== DO-WHILE (ejecuta al menos una vez) ===");
        
        int y = 10;
        
        do {
            System.out.println("DO-WHILE: y = " + y);
            y++;
        } while (y < 5);
        // Imprime "y = 10" una vez, aunque la condición es false
        
        // ========================================
        // MENÚ CON DO-WHILE
        // ========================================
        
        System.out.println();
        System.out.println("=== MENÚ SIMPLE ===");
        
        int opcion = 1;
        
        do {
            System.out.println("1. Ver perfil");
            System.out.println("2. Editar perfil");
            System.out.println("0. Salir");
            System.out.println("Opción seleccionada: " + opcion);
            
            // Aquí iría el código de cada opción
            // En un programa real, leeríamos la opción del usuario
            
            opcion++;
        } while (opcion <= 2);
        
        System.out.println("¡Hasta luego!");
    }
}
```

### Cuándo usar do-while

```java
public class CuandoUsarDoWhile {
    public static void main(String[] args) {
        
        // ========================================
        // ESCENARIOS IDEALES PARA DO-WHILE
        // ========================================
        
        // 1. Menús (siempre mostrar al menos una vez)
        // 2. Validar input (pedir hasta que sea válido)
        // 3. Juegos (al menos una ronda)
        // 4. Menú de confirmación
        
        // Ejemplo: Menú de validación
        String password = "secreto";
        String intento;
        
        // do {
        //     intento = scanner.nextLine();
        //     if (!intento.equals(password)) {
        //         System.out.println("Intenta de nuevo");
        //     }
        // } while (!intento.equals(password));
        
        // System.out.println("¡Acceso concedido!");
        
        // El código anterior simula un login que pide contraseña
        // hasta que coincida, ejecutándose al menos una vez
    }
}
```

---

## Controlar Ciclos: break y continue

### break: Salir del ciclo inmediatamente

```java
public class Break {
    public static void main(String[] args) {
        
        // ========================================
        // BREAK: SALIR DEL CICLO
        // ========================================
        
        System.out.println("=== BUSCAR Y PARAR ===");
        
        for (int i = 1; i <= 10; i++) {
            System.out.println("Buscando... " + i);
            
            if (i == 5) {
                System.out.println("¡Encontrado en posición " + i + "!");
                break;  // Sale del ciclo inmediatamente
            }
        }
        
        System.out.println("Continuación del programa");
        
        // ========================================
        // BREAK EN WHILE
        // ========================================
        
        System.out.println();
        System.out.println("=== WHILE CON BREAK ===");
        
        int numero = 1;
        
        while (true) {  // Ciclo "infinito"
            System.out.println("Número: " + numero);
            
            if (numero == 7) {
                break;  // Sale cuando llega a 7
            }
            numero++;
        }
        
        System.out.println("Fin");
    }
}
```

### continue: Saltar a la siguiente iteración

```java
public class Continue {
    public static void main(String[] args) {
        
        // ========================================
        // CONTINUE: SALTAR ITERACIÓN
        // ========================================
        
        System.out.println("=== NÚMEROS PARES ===");
        
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 1) {
                continue;  // Salta los impares
            }
            System.out.println(i);  // Solo imprime pares
        }
        
        System.out.println();
        
        // ========================================
        // CONTINUE CON MÚLTIPLES CONDICIONES
        // ========================================
        
        System.out.println("=== Saltar CIERTOS NÚMEROS ===");
        
        for (int i = 1; i <= 10; i++) {
            // Saltar múltiplos de 3
            if (i % 3 == 0) {
                continue;
            }
            System.out.println(i);
        }
        
        System.out.println();
        
        // ========================================
        // continue EN WHILE
        // ========================================
        
        System.out.println("=== WHILE CON continue ===");
        
        int i = 0;
        
        while (i < 10) {
            i++;
            
            if (i == 5 || i == 7) {
                continue;  // Salta 5 y 7
            }
            
            System.out.println(i);
        }
    }
}
```

### Diferencia entre break y continue

```java
public class BreakVsContinue {
    public static void main(String[] args) {
        
        System.out.println("=== BREAK (sale del ciclo) ===");
        
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.println("i = " + i);
        }
        // Sale cuando i = 3
        // Output: 1, 2
        
        System.out.println();
        
        System.out.println("=== CONTINUE (pasa a siguiente) ===");
        
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println("i = " + i);
        }
        // Solo salta i = 3
        // Output: 1, 2, 4, 5
    }
}
```

---

## Ciclos Anidados

Un ciclo dentro de otro ciclo.

```java
public class CiclosAnidados {
    public static void main(String[] args) {
        
        // ========================================
        // TABLA DE MULTIPLICAR
        // ========================================
        
        System.out.println("=== TABLA DEL 5 ===");
        
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
        
        System.out.println();
        
        // ========================================
        // TODAS LAS TABLAS
        // ========================================
        
        System.out.println("=== TABLAS DEL 1 AL 3 ===");
        
        for (int tabla = 1; tabla <= 3; tabla++) {
            System.out.println("--- Tabla del " + tabla + " ---");
            
            for (int i = 1; i <= 10; i++) {
                System.out.println(tabla + " x " + i + " = " + (tabla * i));
            }
        }
        
        System.out.println();
        
        // ========================================
        // TRIÁNGULO DE ASTERISCOS
        // ========================================
        
        System.out.println("=== TRIÁNGULO ===");
        
        for (int fila = 1; fila <= 5; fila++) {
            // Imprimir asteriscos
            for (int col = 1; col <= fila; col++) {
                System.out.print("*");
            }
            System.out.println();  // Nueva línea
        }
        // Output:
        // *
        // **
        // ***
        // ****
        // *****
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Sumar números

```java
public class SumarNumeros {
    public static void main(String[] args) {
        
        // Sumar 1 + 2 + 3 + ... + 10
        int suma = 0;
        
        for (int i = 1; i <= 10; i++) {
            suma += i;
        }
        
        System.out.println("Suma de 1 a 10: " + suma);
        
        // Con while
        int suma2 = 0;
        int i = 1;
        
        while (i <= 10) {
            suma2 += i;
            i++;
        }
        
        System.out.println("Suma con while: " + suma2);
    }
}
```

### Ejemplo 2: Factorial de un número

```java
public class Factorial {
    public static void main(String[] args) {
        
        int numero = 5;
        long factorial = 1;
        
        for (int i = 1; i <= numero; i++) {
            factorial *= i;
        }
        
        System.out.println(numero + "! = " + factorial);
    }
}
```

### Ejemplo 3: Validar entrada

```java
public class ValidarInput {
    public static void main(String[] args) {
        
        // Simular validación de edad
        int edad = 15;
        boolean valido = false;
        
        // Intentos (simulado)
        for (int intento = 1; intento <= 3 && !valido; intento++) {
            System.out.println("Intento " + intento);
            
            if (edad >= 18) {
                valido = true;
                System.out.println("¡Edad válida!");
            } else {
                System.out.println("Edad mínima: 18 años");
                edad += 5;  // Simulamos que la edad aumenta
            }
        }
    }
}
```

---

## Ejercicios

### Ejercicio 1: Números del 1 al 100
Imprime los números del 1 al 100 usando un ciclo for.

### Ejercicio 2: Números pares
Imprime los números pares del 2 al 20.

### Ejercicio 3: Sumar hasta límite
Pide números y súmalos hasta que la suma llegue a 100 o más.

### Ejercicio 4: Tabla de multiplicar
Crea la tabla de multiplicar del 7 (7x1 a 7x12).

### Ejercicio 5: Menú interactivo
Crea un menú con do-while que muestre opciones hasta que el usuario elija salir.

### Ejercicio 6: Fibonacci
Imprime los primeros 10 números de Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34

### Ejercicio 7: Contador con continue
Imprime los números del 1 al 20, pero salta los múltiplos de 5.

---

## Resumen

| Ciclo | Cuándo usarlo |
|-------|--------------|
| for | Cuando sabes las iteraciones |
| while | Cuando no sabes las iteraciones |
| do-while | Cuando necesitas al menos 1 iteración |

- **break**: Sale del ciclo inmediatamente
- **continue**: Pasa a la siguiente iteración

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Funciones/Métodos](../05-funciones/README.md)** en Java.