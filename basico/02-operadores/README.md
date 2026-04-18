# Operadores en Java

## Índice
1. [¿Qué son los Operadores?](#qué-son-los-operadores)
2. [Operadores Aritméticos](#operadores-aritméticos)
3. [Operadores de Comparación](#operadores-de-comparación)
4. [Operadores Lógicos](#operadores-lógicos)
5. [Operadores de Asignación](#operadores-de-asignación)
6. [Operadores de Incremento/Decremento](#operadores-de-incrementodecremento)
7. [Precedencia de Operadores](#precedencia-de-operadores)
8. [Ejemplos Prácticos](#ejemplos-prácticos)
9. [Ejercicios](#ejercicios)

---

## ¿Qué son los Operadores?

Los **operadores** son símbolos que le indican al computador qué operación realizar. Son esenciales para hacer cálculos y tomar decisiones.

```
┌─────────────────────────────────────────────────────┐
│                OPERADORES                           │
├─────────────────────────────────────────────────────┤
│  Aritméticos:  +  -  *  /  %                        │
│  Comparación: ==  !=  >  <  >=  <=                   │
│  Lógicos:     &&  ||  !                            │
│  Asignación:  =  +=  -=  *=  /=  %=                 │
└─────────────────────────────────────────────────────┘
```

---

## Operadores Aritméticos

Se usan para realizar operaciones matemáticas básicas.

| Operador | Nombre | Ejemplo | Resultado |
|----------|--------|---------|-----------|
| `+` | Suma | `5 + 3` | `8` |
| `-` | Resta | `5 - 3` | `2` |
| `*` | Multiplicación | `5 * 3` | `15` |
| `/` | División | `5 / 3` | `1` (enteros) |
| `%` | Módulo (resto) | `5 % 3` | `2` |

### Ejemplos detallados

```java
public class OperadoresAritmeticos {
    public static void main(String[] args) {
        
        // Variables para los ejemplos
        int a = 10;
        int b = 3;
        
        // SUMA (+)
        int suma = a + b;        // 13
        int sumaNeg = a + (-5);   // 5
        
        // RESTA (-)
        int resta = a - b;        // 7
        int restaNeg = a - (-5);  // 15
        
        // MULTIPLICACIÓN (*)
        int multi = a * b;        // 30
        int multiNeg = a * (-3); // -30
        
        // DIVISIÓN (/)
        // IMPORTANTE: La división entera descarta el resto
        int divEntera = a / b;    // 3 (se pierde el resto 1)
        int divNeg = a / (-3);   // -3
        
        // MÓDULO (%) - Returns el resto de la división
        int modulo = a % b;      // 1 (10 = 3*3 + 1)
        int moduloNeg = a % (-3); // 1
        
        // División con decimales (al menos un operando debe ser double)
        double divDecimal = (double) a / b; // 3.333...
        
        // Imprimir resultados
        System.out.println("=== OPERADORES ARITMÉTICOS ===");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multi);
        System.out.println("División entera: " + divEntera);
        System.out.println("División decimal: " + divDecimal);
        System.out.println("Módulo: " + modulo);
    }
}
```

### Casos especiales de división

```java
public class DivisionEspecial {
    public static void main(String[] args) {
        
        // División entre enteros siempre da entero
        System.out.println("7 / 2 = " + (7 / 2));         // 3
        System.out.println("7 / 2 = " + (7.0 / 2));       // 3.5 (decimal)
        
        // División por cero
        // int resultado = 10 / 0;  // ERROR: ArithmeticException
        
        // Pero con doubles sí funciona
        double resultado = 10.0 / 0;  // Infinity (Infinito)
        System.out.println("10.0 / 0 = " + resultado);
        
        // Módulo con números negativos
        System.out.println("7 % 2 = " + (7 % 2));        // 1
        System.out.println("-7 % 2 = " + (-7 % 2));      // -1
        System.out.println("7 % -2 = " + (7 % -2));     // 1
    }
}
```

---

## Operadores de Comparación

Se usan para comparar dos valores. **Siempre devuelven un boolean** (true o false).

| Operador | Nombre | Ejemplo | Resultado |
|----------|--------|---------|-----------|
| `==` | Igual a | `5 == 5` | `true` |
| `!=` | Diferente de | `5 != 3` | `true` |
| `>` | Mayor que | `5 > 3` | `true` |
| `<` | Menor que | `5 < 3` | `false` |
| `>=` | Mayor o igual | `5 >= 5` | `true` |
| `<=` | Menor o igual | `5 <= 3` | `false` |

### Ejemplos

```java
public class OperadoresComparacion {
    public static void main(String[] args) {
        
        int x = 10;
        int y = 20;
        int z = 10;
        
        // IGUALDAD (==)
        boolean igual = (x == z);  // true (ambos son 10)
        boolean igualFalse = (x == y); // false
        
        // DIFERENCIA (!=)
        boolean diferente = (x != y);  // true (10 != 20)
        boolean diferenteFalse = (x != z); // false (10 == 10)
        
        // MAYOR QUE (>)
        boolean mayor = (y > x);   // true (20 > 10)
        boolean mayorFalse = (x > z); // false (10 > 10 es falso)
        
        // MENOR QUE (<)
        boolean menor = (x < y);    // true (10 < 20)
        
        // MAYOR O IGUAL (>=)
        boolean mayorIgual = (x >= z); // true (10 >= 10)
        boolean mayorIgual2 = (y >= x); // true
        
        // MENOR O IGUAL (<=)
        boolean menorIgual = (x <= z); // true
        
        // Comparar Strings (¡OJO! No se usa ==)
        String nombre1 = "Juan";
        String nombre2 = new String("Juan");
        // nombre1 == nombre2  // FALSE - compara referencias
        // nombre1.equals(nombre2)  // TRUE - compara contenido
        
        System.out.println("=== OPERADORES DE COMPARACIÓN ===");
        System.out.println("x = " + x + ", y = " + y + ", z = " + z);
        System.out.println();
        System.out.println("x == z: " + igual);
        System.out.println("x != y: " + diferente);
        System.out.println("y > x: " + mayor);
        System.out.println("x < y: " + menor);
        System.out.println("x >= z: " + mayorIgual);
        System.out.println("x <= z: " + menorIgual);
    }
}
```

---

## Operadores Lógicos

Se usan para combinar expresiones booleanas. **Siempre devuelven un boolean**.

| Operador | Nombre | Descripción |
|----------|--------|-------------|
| `&&` | AND (Y) | true solo si ambos son true |
| `\|\|` | OR (O) | true si al menos uno es true |
| `!` | NOT (NO) | Invierte el valor (true ↔ false) |

### Tabla de verdad

| A | B | A && B | A \|\| B | !A |
|--|--|--------|---------|-----|
| true | true | true | true | false |
| true | false | false | true | false |
| false | true | false | true | true |
| false | false | false | false | true |

### Ejemplos

```java
public class OperadoresLogicos {
    public static void main(String[] args) {
        
        boolean esMayor = true;
        boolean tieneCredito = false;
        boolean esEstudiante = true;
        
        // AND (&&) - Ambos deben ser true
        boolean puedeComprar = esMayor && tieneCredito;
        // true && false = false
        
        // OR ( || ) - Al menos uno debe ser true
        boolean puedeEntrar = esMayor || tieneCredito;
        // true || false = true
        
        // NOT (!) - Invierte el valor
        boolean noEsMayor = !esMayor;       // false
        boolean noTieneCredito = !tieneCredito; // true
        
        // Combinaciones complejas
        boolean caso1 = (esMayor && tieneCredito) || esEstudiante;
        // (true && false) || true = true || true = true
        
        boolean caso2 = !esMayor && !tieneCredito;
        // false && true = false
        
        boolean caso3 = !(esMayor || esEstudiante);
        // !(true || true) = !true = false
        
        System.out.println("=== OPERADORES LÓGICOS ===");
        System.out.println("esMayor = " + esMayor);
        System.out.println("tieneCredito = " + tieneCredito);
        System.out.println("esEstudiante = " + esEstudiante);
        System.out.println();
        System.out.println("puedeComprar (esMayor && tieneCredito): " + puedeComprar);
        System.out.println("puedeEntrar (esMayor || tieneCredito): " + puedeEntrar);
        System.out.println("noEsMayor (!esMayor): " + noEsMayor);
        
        // Ejemplo práctico: verificar si puede conducir
        int edad = 20;
        boolean tieneLicencia = true;
        boolean tieneAlcohol = false;
        
        boolean puedeConducir = edad >= 18 && tieneLicencia && !tieneAlcohol;
        System.out.println();
        System.out.println("Puede conducir: " + puedeConducir);
        
        // Evaluación de cortocircuito (short-circuit)
        // Si la primera condición es false, no evalúa la segunda
        boolean resultado = false && (1/0 == 0); // No da error por cortocircuito
        System.out.println("Evaluación cortocircuito: " + resultado);
    }
}
```

---

## Operadores de Asignación

Se usan para asignar valores a variables.

| Operador | Ejemplo | Equivalente a |
|---------|--------|---------------|
| `=` | `x = 5` | Asigna 5 a x |
| `+=` | `x += 3` | `x = x + 3` |
| `-=` | `x -= 3` | `x = x - 3` |
| `*=` | `x *= 3` | `x = x * 3` |
| `/=` | `x /= 3` | `x = x / 3` |
| `%=` | `x %= 3` | `x = x % 3` |

### Ejemplos

```java
public class OperadoresAsignacion {
    public static void main(String[] args) {
        
        int x = 10;
        
        // Asignación simple
        System.out.println("x inicial: " + x);
        
        // += (suma y asigna)
        x += 5;   // x = x + 5 = 15
        System.out.println("x += 5: " + x);
        
        // -= (resta y asigna)
        x -= 3;   // x = x - 3 = 12
        System.out.println("x -= 3: " + x);
        
        // *= (multiplica y asigna)
        x *= 2;   // x = x * 2 = 24
        System.out.println("x *= 2: " + x);
        
        // /= (divide y asigna)
        x /= 4;   // x = x / 4 = 6
        System.out.println("x /= 4: " + x);
        
        // %= (módulo y asigna)
        x %= 5;   // x = x % 5 = 1
        System.out.println("x %= 5: " + x);
        
        // También funcionan con strings
        String saludo = "Hola";
        saludo += " Mundo";  // "Hola Mundo"
        System.out.println("String: " + saldo);
    }
}
```

---

## Operadores de Incremento/Decremento

Aumentan o disminuyen el valor de una variable en 1.

| Operador | Nombre | Descripción |
|----------|--------|-------------|
| `++` | Incremento | Suma 1 al valor |
| `--` | Decremento | Resta 1 al valor |

### Prefijo vs Sufijo

```java
public class IncrementoDecremento {
    public static void main(String[] args) {
        
        int a = 5;
        int b;
        
        // PREFIJO (++a): Primero incrementa, luego usa el valor
        b = ++a;  // a = 6, luego b = 6
        // Equivalente: a = a + 1; b = a;
        
        int x = 5;
        int y;
        
        // SUFIJO (x++): Primero usa el valor, luego incrementa
        y = x++;  // y = 5, luego x = 6
        // Equivalente: y = x; x = x + 1;
        
        System.out.println("=== PREFIJO ++a ===");
        a = 5;
        b = ++a;
        System.out.println("b = ++a: b = " + b + ", a = " + a);
        
        System.out.println();
        System.out.println("=== SUFIJO a++ ===");
        x = 5;
        y = x++;
        System.out.println("y = x++: y = " + y + ", x = " + x);
        
        // Ejemplo en ciclos (se verá más adelante)
        System.out.println();
        System.out.println("=== EN CICLOS ===");
        
        int i = 1;
        System.out.println("i++ en print: " + i++);  // Imprime 1, luego incrementa
        System.out.println("i después: " + i);   // Ahora es 2
        
        int j = 1;
        System.out.println("++j en print: " + ++j); // Incrementa, luego imprime 2
        System.out.println("j después: " + j);    // Es 2
        
        // Lo mismo aplica para --
    }
}
```

---

## Precedencia de Operadores

Cuando hay múltiples operadores, Java evalúa en un orden específico.

### Orden de precedencia (de mayor a menor)

```
1. ( ) [paréntesis]
2. ++ -- [incremento/decremento]
3. * / % [multiplicación, división, módulo]
4. + - [suma, resta]
5. < > <= >= [comparación]
6. == != [igualdad]
7. && [AND]
8. || [OR]
9. = += -= *= /= %= [asignación]
```

### Ejemplos de precedencia

```java
public class Precedencia {
    public static void main(String[] args) {
        
        // Sin paréntesis: primero *, luego +
        int resultado1 = 2 + 3 * 4;  // 14 (no 20)
        
        // Con paréntesis: lo que está dentro se evalúa primero
        int resultado2 = (2 + 3) * 4;  // 20
        
        // Más ejemplos
        int a = 10;
        int b = 5;
        int c = 2;
        
        int ej1 = a + b * c;      // 10 + (5*2) = 20
        int ej2 = (a + b) * c;    // (10+5)*2 = 30
        int ej3 = a + b * c - a / 2; // 10 + 10 - 5 = 15
        int ej4 = (a + b) * (c - 1); // 15 * 1 = 15
        
        // En expresiones booleanas
        boolean comp1 = 2 + 3 > 4;       // true (5 > 4)
        boolean comp2 = 2 + 3 > 4 && 1 < 2; // true && true = true
        boolean comp3 = 2 + 3 > (4 && 1) < 2; // ERROR de sintaxis
        
        System.out.println("=== PRECEDENCIA ===");
        System.out.println("2 + 3 * 4 = " + resultado1);
        System.out.println("(2 + 3) * 4 = " + resultado2);
        System.out.println("10 + 5 * 2 = " + ej1);
        System.out.println("(10 + 5) * 2 = " + ej2);
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Calculadora simple

```java
public class CalculadoraSimple {
    public static void main(String[] args) {
        
        int num1 = 10;
        int num2 = 3;
        
        // Todas las operaciones
        System.out.println("=== CALCULADORA ===");
        System.out.println("Num1: " + num1 + ", Num2: " + num2);
        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));
        System.out.println("División: " + (num1 / num2));
        System.out.println("Módulo: " + (num1 % num2));
    }
}
```

### Ejemplo 2: Verificar mayoría de edad

```java
public class VerificarEdad {
    public static void main(String[] args) {
        
        int edad = 17;
        boolean tieneAutorizacion = false;
        
        // Puede entrar solo si es mayor de edad O tiene autorización
        boolean puedeEntrar = (edad >= 18) || tieneAutorizacion;
        
        System.out.println("Edad: " + edad);
        System.out.println("Tiene autorización: " + tieneAutorizacion);
        System.out.println("Puede entrar: " + puedeEntrar);
    }
}
```

### Ejemplo 3: Cálculo de IMC

```java
public class CalculoIMC {
    public static void main(String[] args) {
        
        double peso = 70;      // kg
        double altura = 1.75; // metros
        
        // IMC = peso / altura²
        double imc = peso / (altura * altura);
        
        // clasificando el IMC
        String clasificacion;
        
        if (imc < 18.5) {
            clasificacion = "Bajo peso";
        } else if (imc < 25) {
            clasificacion = "Peso normal";
        } else if (imc < 30) {
            clasificacion = "Sobrepeso";
        } else {
            clasificacion = "Obesidad";
        }
        
        System.out.println("=== CALCULADORA IMC ===");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("IMC: " + imc);
        System.out.println("Clasificación: " + clasificacion);
    }
}
```

---

## Ejercicios

### Ejercicio 1: Calcula el área de un triángulo
Dados base = 8 y altura = 5, calcula el área usando la fórmula: área = (base × altura) / 2

### Ejercicio 2: Verifica comparación
Crea dos variables x = 15, y = 20. Imprime:
- x es mayor que y
- x es menor que y
- x e y son iguales

### Ejercicio 3: Lógica de descuento
Un cliente aplica descuento si:
- Es miembro (tieneMembresia = true) Y
- El compra es mayor a $100 (compra = 150)

Determina si aplica el descuento.

### Ejercicio 4: Incremento странный
Sin ejecutar, calcula el valor finale de a después de:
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

---

## Resumen

- **Aritméticos**: `+`, `-`, `*`, `/`, `%`
- **Comparación**: `==`, `!=`, `>`, `<`, `>=`, `<=`
- **Lógicos**: `&&`, `||`, `!`
- **Asignación**: `=`, `+=`, `-=`, `*=`, `/=`, `%=`
- **Incremento**: `++`, `--`
- **Precedencia**: Paréntesis → Aritméticos → Comparación → Lógicos → Asignación

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Condicionales](../03-condicionales/README.md)** en Java.