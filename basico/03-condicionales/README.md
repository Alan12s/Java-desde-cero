# Condicionales en Java

## Índice
1. [¿Qué son las Condicionales?](#qué-son-las-condicionales)
2. [Sentencia if-else](#sentencia-if-else)
3. [Sentencia switch](#sentencia-switch)
4. [Operador Ternario](#operador-ternario)
5. [Anidamiento de Condicionales](#anidamiento-de-condicionales)
6. [Ejemplos Prácticos](#ejemplos-prácticos)
7. [Ejercicios](#ejercicios)

---

## ¿Qué son las Condicionales?

Las **condicionales** permiten tomar decisiones en el código basándose en condiciones. El programa ejecutará diferentes bloques de código dependiendo de si una condición es verdadera (true) o falsa (false).

```
┌─────────────────────────────────────────────────────┐
│              CONDICIONALES                          │
├─────────────────────────────────────────────────────┤
│  if (condición) {                                  │
│      // código si condición es true                │
│  } else {                                         │
│      // código si condición es false              │
│  }                                                │
│                                                     │
│  switch (variable) {                               │
│      case valor1:                                  │
│          // código                                 │
│          break;                                    │
│      default:                                      │
│          // código por defecto                      │
│  }                                                │
└─────────────────────────────────────────────────────┘
```

---

## Sentencia if-else

### Sintaxis básica

```java
// Forma simple: if
if (condición) {
    // código que se ejecuta si la condición es true
}

// if-else
if (condición) {
    // código si true
} else {
    // código si false
}

// if-else if-else (múltiples condiciones)
if (condición1) {
    // código si condición1 es true
} else if (condición2) {
    // código si condición2 es true
} else {
    // código si ninguna condición es true
}
```

### Ejemplos detallados

```java
public class IfElseBasico {
    public static void main(String[] args) {
        
        int edad = 18;
        
        // if simple
        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }
        
        System.out.println();
        
        // if-else
        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("Es menor de edad");
        }
        
        System.out.println();
        
        // if-else if-else
        int nota = 75;
        
        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 70) {
            System.out.println("Bien");
        } else if (nota >= 50) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
        
        // Sin llaves (solo una línea)
        if (edad >= 18)
            System.out.println("Mayor");
        else
            System.out.println("Menor");
        
        // Múltiples condiciones con && (AND)
        int edad2 = 25;
        boolean tieneCredito = true;
        
        if (edad2 >= 18 && tieneCredito) {
            System.out.println("Puede comprar");
        }
        
        // Múltiples condiciones con || (OR)
        boolean esEstudiante = true;
        boolean esProfesor = false;
        
        if (esEstudiante || esProfesor) {
            System.out.println("Tiene descuento");
        }
    }
}
```

### Notas importantes sobre if

```java
public class IfNotas {
    public static void main(String[] args) {
        
        // La condición DEBE ser boolean
        // Esto causaría error:
        // if (1) { }  // Error: 1 no es boolean
        
        // Comparación correcta
        int x = 5;
        if (x == 5) {  // true
            System.out.println("x es 5");
        }
        
        // Verificar si un boolean es true (forma simplificada)
        boolean activo = true;
        
        if (activo) { }              // Correcto
        if (activo == true) { }      // Redundante pero válido
        // if (activo = true) { }    // ERROR: esto asigna, no compara!
        
        // Verificar si es false
        boolean tieneError = false;
        
        if (!tieneError) { }                    // Correcto
        if (tieneError == false) { }            // Válido pero largo
        // if (tieneError = false) { }          // ERROR: asignación!
        
        // Comparar Strings (¡NO usar ==!)
        String nombre = "Juan";
        
        if (nombre.equals("Juan")) { }        // Correcto
        if (nombre == "Juan") { }              //¡ERROR! Compara referencias
        
        // Comparar safely con null
        String texto = null;
        
        if (texto != null && texto.equals("Juan")) { }  // Con null check
        // if (texto.equals("Juan")) { }               //¡ERROR! NullPointerException
    }
}
```

---

## Sentencia switch

Se usa cuando hay múltiples casos discretos para verificar.

### Sintaxis

```java
switch (variable) {
    case valor1:
        // código para valor1
        break;
    case valor2:
        // código para valor2
        break;
    case valor3:
        // código para valor3
        break;
    default:
        // código si no coincide ningún caso
        break;  // opcional al final
}
```

### Ejemplos

```java
public class SwitchBasico {
    public static void main(String[] args) {
        
        int dia = 3;
        
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
            case 7:
                System.out.println("Fin de semana");
                break;
            default:
                System.out.println("Día inválido");
                break;
        }
        
        // Con Strings (desde Java 7)
        String opcion = "C";
        
        switch (opcion) {
            case "A":
                System.out.println("Opción A");
                break;
            case "B":
                System.out.println("Opción B");
                break;
            case "C":
                System.out.println("Opción C");
                break;
            default:
                System.out.println("Opción desconocido");
        }
        
        // Switch expression (Java 14+)
        // forma moderna de switch
        String resultado = switch (dia) {
            case 1, 2, 3, 4, 5 -> "Día laborable";
            case 6, 7 -> "Fin de semana";
            default -> "Día inválido";
        };
        System.out.println(resultado);
    }
}
```

### Error común:忘记 break

```java
public class SwitchSinBreak {
    public static void main(String[] args) {
        
        int opcion = 2;
        
        // Sin break, el código "cae" al siguientes caso
        // Esto Usually no es lo que queremos
        switch (opcion) {
            case 1:
                System.out.println("Caso 1");
                // sin break - cae al siguiente
            case 2:
                System.out.println("Caso 2");
                // sin break - cae al siguiente  
            case 3:
                System.out.println("Caso 3");
                break;
            default:
                System.out.println("Default");
        }
        // Output: Caso 2, Caso 3
    }
}
```

---

## Operador Ternario

 Forma corta de if-else para asignaciones simples.

### Sintaxis

```java
variable = (condición) ? valorSiTrue : valorSiFalse;
```

### Ejemplos

```java
public class OperadorTernario {
    public static void main(String[] args) {
        
        int edad = 20;
        
        // If-else tradicional
        String mensaje1;
        if (edad >= 18) {
            mensaje1 = "Mayor de edad";
        } else {
            mensaje1 = "Menor de edad";
        }
        
        // Ternario (mismo resultado)
        String mensaje2 = (edad >= 18) ? "Mayor de edad" : "Menor de edad";
        
        // Con números
        int a = 10;
        int b = 20;
        
        int mayor = (a > b) ? a : b;  // 20
        
        // Ternario anidado (cuidado, difícil de leer)
        int nota = 75;
        String resultado = (nota >= 90) ? "A" : 
                          (nota >= 80) ? "B" : 
                          (nota >= 70) ? "C" : "D";
        
        System.out.println("Mensaje: " + mensaje2);
        System.out.println("Mayor: " + mayor);
        System.out.println("Nota: " + nota + " = " + resultado);
        
        // Útil para valores por defecto
        String nombre = null;
        String nombreMostrar = (nombre != null) ? nombre : "Anónimo";
        System.out.println("Nombre: " + nombreMostrar);
    }
}
```

---

## Anidamiento de Condicionales

```java
public class CondicionalesAnidadas {
    public static void main(String[] args) {
        
        int edad = 25;
        boolean tieneCredito = true;
        boolean tieneMembresia = false;
        
        // if anidado
        if (edad >= 18) {
            if (tieneCredito) {
                System.out.println("Puede comprar");
            } else if (tieneMembresia) {
                System.out.println("Puede comprar con membresía");
            } else {
                System.out.println("No puede comprar");
            }
        } else {
            System.out.println("No puede comprar (menor de edad)");
        }
        
        // Equivalent con operadores lógicos
        if (edad >= 18 && (tieneCredito || tieneMembresia)) {
            System.out.println("Puede comprar");
        } else {
            System.out.println("No puede comprar");
        }
        
        // Ejemplo: Calculadora de descuento
        double compra = 150;
        boolean esNavidad = false;
        boolean esMiembro = true;
        double descuento = 0;
        
        if (compra >= 100) {
            if (esNavidad) {
                descuento = 0.20;  // 20% en Navidad
            } else if (esMiembro) {
                descuento = 0.10;  // 10% miembro
            } else {
                descuento = 0.05;  // 5% normal
            }
        }
        
        double total = compra - (compra * descuento);
        
        System.out.println("Compra: " + compra);
        System.out.println("Descuento: " + (descuento * 100) + "%");
        System.out.println("Total: " + total);
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Verificar número par/impar

```java
public class ParImpar {
    public static void main(String[] args) {
        
        int numero = 7;
        
        // Usando módulo
        if (numero % 2 == 0) {
            System.out.println(numero + " es par");
        } else {
            System.out.println(numero + " es impar");
        }
        
        // Con operador ternario
        String tipo = (numero % 2 == 0) ? "par" : "impar";
        System.out.println(tipo);
    }
}
```

### Ejemplo 2: Calculadora de IMC

```java
public class ClasificacionIMC {
    public static void main(String[] args) {
        
        double peso = 70;
        double altura = 1.65;  // en metros
        
        double imc = peso / (altura * altura);
        
        String clasificacion;
        
        if (imc < 18.5) {
            classificacion = "Bajo peso";
        } else if (imc < 25) {
            clasificacion = "Peso normal";
        } else if (imc < 30) {
            clasificacion = "Sobrepeso";
        } else {
            clasificacion = "Obesidad";
        }
        
        System.out.println("IMC: " + imc);
        System.out.println("Clasificación: " + clasificacion);
    }
}
```

### Ejemplo 3: Menú de opciones

```java
public class MenuOpciones {
    public static void main(String[] args) {
        
        int opcion = 2;
        
        switch (opcion) {
            case 1:
                System.out.println("Nuevo usuario");
                break;
            case 2:
                System.out.println("Buscar");
                break;
            case 3:
                System.out.println("Modificar");
                break;
            case 4:
                System.out.println("Eliminar");
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}
```

### Ejemplo 4: Sistema de login simple

```java
public class LoginSimple {
    public static void main(String[] args) {
        
        String usuarioIngresado = "admin";
        String contrasenaIngresada = "1234";
        
        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "admin123";
        
        if (usuarioIngresado.equals(usuarioCorrecto)) {
            if (contrasenaIngresada.equals(contrasenaCorrecta)) {
                System.out.println("¡Bienvenido!");
            } else {
                System.out.println("Contraseña incorrecta");
            }
        } else {
            System.out.println("Usuario incorrecto");
        }
        
        // Forma más簡潔
        if (usuarioIngresado.equals(usuarioCorrecto) && 
            contrasenaIngresada.equals(contrasenaCorrecta)) {
            System.out.println("¡Bienvenido!");
        } else {
            System.out.println("Credenciales inválidas");
        }
    }
}
```

---

## Ejercicios

### Ejercicio 1: Positivo/Negativo/Cero
Escribe un programa que determine si un número es positivo, negativo o cero.

### Ejercicio 2: Mayor de tres números
Encontrar el mayor de tres números.

### Ejercicio 3: Año bisiesto
Un año es bisiesto si:
- Es divisible por 4 Y NO por 100, O
- Es divisible por 400

Determina si 2024 y 2023 son bisiestos.

### Ejercicio 4: Calculadora simple
Crea una calculadora con switch que permita suma, resta, multiplicación y división.

### Ejercicio 5: Descuento por cantidad
- 0-10 unidades: sin descuento
- 11-30: 10% descuento
- 31-50: 20% descuento
- Más de 50: 30% descuento

Calcula el precio final.

---

## Resumen

- **if**: Para condiciones simples
- **if-else**: Para dos caminos
- **if-else if**: Para múltiples condiciones
- **switch**: Cuando hay valores fijos
- ** ternario**: Para asignaciones simples

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Ciclos](../04-ciclos/README.md)** en Java.