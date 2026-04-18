# Variables y Tipos de Datos en Java

## Índice
1. [¿Qué es una Variable?](#qué-es-una-variable)
2. [Declaración de Variables](#declaración-de-variables)
3. [Tipos de Datos Primitivos](#tipos-de-datos-primitivos)
4. [Tipos de Referencia](#tipos-de-referencia)
5. [Conversión de Tipos](#conversión-de-tipos)
6. [Ejemplos Prácticos](#ejemplos-prácticos)
7. [Ejercicios](#ejercicios)

---

## ¿Qué es una Variable?

Una **variable** es un contenedor que almacena un valor en la memoria del computador. Piensa en ella como una caja con una etiqueta (nombre) donde guardas información.

Una variable tiene tres partes importantes:

1. **Nombre (identificador)**: Cómo la identificamos
2. **Tipo de dato**: Qué tipo de información guarda
3. **Valor**: La información que contiene

```
┌─────────────────────────────────────┐
│           VARIABLE                   │
│  ┌─────────────────────────────┐   │
│  │      int edad = 25;          │   │
│  └─────────────────────────────┘   │
│     │       │       │              │
│   nombre   tipo    valor           │
└─────────────────────────────────────┘
```

---

## Declaración de Variables

### Sintaxis básica

```java
// Forma completa: tipo nombre = valor;
int edad = 25;

// Declarar sin inicializar (luego se le asigna valor)
int edad;
edad = 25;

// Declarar múltiples variables del mismo tipo
int x = 5, y = 10, z = 15;
```

### Reglas para nombrar variables

1. **Puede contener**: Letras (a-z, A-Z), números (0-9), guión bajo (_), signo dollar ($)
2. **Debe empezar**: Con una letra, guión bajo o signo dollar (NO con un número)
3. **Distingue mayúsculas de minúsculas**: `edad` y `Edad` son diferentes
4. **No puede ser una palabra reservada** de Java (como `int`, `if`, `class`)
5. **Convenciones建议**:
   - Usar nombres descriptivos en inglés o español (edad = age, nombre = name)
   - camelCase para nombres compuestos: `miEdadActual`, `nombreCompleto`
   - Variables de una sola letra (i, j, k) se usan en ciclos

### Palabras reservadas (NO usar como nombres de variable)

```java
// Estas palabras tiene significado especial en Java
// class, public, private, int, double, if, else, for, while, return, 
// void, static, new, this, super, extends, implements, import, package, 
// true, false, null, try, catch, finally, throw, throws
```

---

## Tipos de Datos Primitivos

Java tiene 8 tipos de datos primitivos. Se llaman "primitivos" porque son los más básicos y no son objetos.

### Tabla de tipos primitivos

| Tipo | Tamaño | Rango de valores | Ejemplo | Descripción |
|------|--------|----------------|---------|-------------|
| `byte` | 8 bits | -128 a 127 | `byte edad = 25;` | Número muy pequeño |
| `short` | 16 bits | -32,768 a 32,767 | `short poblacion = 32000;` | Número pequeño |
| `int` | 32 bits | -2,147,483,648 a 2,147,483,647 | `int temperatura = -10;` | Número entero |
| `long` | 64 bits | -9,223,372,036,854,775,808 a 9,223,372,036,854,775,807 | `long poblacionMundial = 8000000000L;` | Número entero grande |
| `float` | 32 bits | Aproximadamente ±3.40282347E+38 | `float precio = 19.99f;` | Número decimal |
| `double` | 64 bits | Aproximadamente ±1.79769313486231570E+308 | `double altura = 1.75;` | Número decimal preciso |
| `boolean` | 1 bit | true o false | `boolean activo = true;` | Valor lógico |
| `char` | 16 bits | Un carácter Unicode | `char genero = 'M';` | Un solo carácter |

### Ejemplos detallados de cada tipo

#### 1. Números enteros (byte, short, int, long)

```java
public classTiposEnteros {
    public static void main(String[] args) {
        // byte: para números pequeños (-128 a 127)
        byte edadMinima = 18;
        byte diasSemana = 7;
        
        // short: para números modestos (-32,768 a 32,767)
        short poblacionCiudad = 45000;
        short maximoJugadores = 100;
        
        // int: el più usato per numeri interi ( estándar)
        int temperatura = -5;
        int annoActual = 2026;
        int poblacionPais = 330000000;
        
        // long: para números muy grandes
        // NOTA: Always agregar 'L' al final
        long poblacionMundial = 8000000000L;
        long distanciaEstrellas = 9460000000000L;
        
        // Imprimir valores
        System.out.println("Edad mínima: " + edadMinima);
        System.out.println("Población ciudad: " + poblacionCiudad);
        System.out.println("Temperatura: " + temperatura);
        System.out.println("Año actual: " + annoActual);
        System.out.println("Población mundial: " + poblacionMundial);
    }
}
```

#### 2. Números decimales (float, double)

```java
public classNumerosDecimales {
    public static void main(String[] args) {
        // float: precisão menor, menor uso de memoria
        // NOTA: Always agregar 'f' o 'F' al final
        float precioProducto = 29.99f;
        float alturaPersona = 1.75f;
        float piAproximado = 3.1416f;
        
        // double: precisão maior (recomendado para cálculos)
        double precioExact = 29.99;
        double alturaExact = 1.756;
        double piExacto = 3.141592653589793;
        double velocidadLuz = 299792.458; // km/s
        
        // Imprimir valores
        System.out.println("Precio: " + precioProducto);
        System.out.println("Altura: " + alturaPersona);
        System.out.println("Pi: " + piExacto);
        System.out.println("Velocidad luz: " + velocidadLuz + " km/s");
    }
}
```

**Diferencia entre float y double**:
- `float`: 7 decimales de precisión
- `double`: 15 decimales de precisión
- Ejemplo de diferencia:
  ```java
  float f = 1.123456789f;    // Se guarda como 1.1234567
  double d = 1.123456789;    // Se guarda como 1.123456789
  ```

#### 3. Boolean (valores lógicos)

```java
public classBooleanos {
    public static void main(String[] args) {
        // boolean: solo puede tener dos valores
        boolean esMayorDeEdad = true;
        boolean tieneCredito = false;
        boolean estaActivo = true;
        boolean esEstudiante = false;
        
        // Usar en condiciones (se ve más adelante)
        if (esMayorDeEdad) {
            System.out.println("Es mayor de edad");
        }
        
        if (!tieneCredito) {
            System.out.println("No tiene crédito");
        }
        
        // Operadores lógicos (AND, OR)
        boolean puedeComprar = esMayorDeEdad && tieneCredito;
        boolean puedeEntrar = esEstudiante || tieneCredito;
        
        System.out.println("Puede comprar: " + puedeComprar);
        System.out.println("Puede entrar: " + puedeEntrar);
    }
}
```

#### 4. Char (carácter único)

```java
public classCaracteres {
    public static void main(String[] args) {
        // char: almacena un SOLO carácter
        // Se usa con comillas simples ''
        char inicial = 'A';
        char letra = 'ñ';
        char numero = '7';  // Es el carácter '7', NO el número 7
        char simbolo = '$';
        char espacio = ' ';   // Un espacio en blanco
        
        // Caracteres especiales (sequencias de escape)
        char nuevaLinea = '\n';    // Salto de línea
        char tabulador = '\t';      // Tabulación
        char comillaDoble = '\"'; // Comilla doble
        char barraInvertida = '\\'; // Barra \
        
        // Valores Unicode (código numérico)
        char corazon = '\u2764';  // ♥
        char euro = '\u20AC';    // €
        
        System.out.println("Inicial: " + inicial);
        System.out.println("Símbolo: " + simbolo);
        System.out.println("Corazón: " + corazon);
        System.out.println("Euro: " + euro);
    }
}
```

**Diferencia entre char y String**:
```java
char c = 'A';      // Un solo carácter (tipo primitivo)
String s = "ABC"; // Uno o más caracteres (tipo de referencia)
```

---

## Tipos de Referencia

Los **tipos de referencia** son objetos que se crean usando clases. A diferencia de los primitivos, estos pueden ser `null` (ausencia de valor) y tener métodos.

### String (Cadena de texto)

```java
public classStrings {
    public static void main(String[] args) {
        // String es una clase, no un tipo primitivo
        // Se crea con comillas dobles ""
        String nombre = "Juan Pérez";
        String ciudad = "Madrid";
        String vacio = "";  // Cadena vacía
        String nulo = null; // Sin valor (cuidado con null!)
        
        // Operaciones comunes con strings
        int longitud = nombre.length(); // 10
        String mayusculas = nombre.toUpperCase(); // "JUAN PÉREZ"
        String minusculas = nombre.toLowerCase(); // "juan pérez"
        boolean contiene = nombre.contains("Juan"); // true
        String reemplazado = nombre.replace("Juan", "Pedro"); // "Pedro Pérez"
        
        // Concatenar strings (unir)
        String saludo = "Hola, " + nombre + "!";
        String completo = "Me llamo " + nombre + " y soy de " + ciudad;
        
        // Imprimir
        System.out.println("Nombre: " + nombre);
        System.out.println("Longitud: " + longitud);
        System.out.println("Mayúsculas: " + mayusculas);
        System.out.println("Saludo: " + saludo);
    }
}
```

### Diferencia entre Tipos Primitivos y de Referencia

```java
public classDiferenciaTipos {
    public static void main(String[] args) {
        // TIPOS PRIMITIVOS se guardan directamente en la variable
        int numero = 5;
        double decimal = 3.14;
        boolean activo = true;
        char letra = 'A';
        
        // TIPOS DE REFERENCIA guardan una referencia (dirección) al objeto
        String texto = "Hola";  // El objeto String está en memoria, texto apunta a él
        Integer objetoNumero = 10; // Objeto Integer (wrapper de int)
        
        // DIFERENCIA CLAVE: Los primitivos NO pueden ser null
        // Esto causa error: int num = null;  // ERROR!
        
        // Los de referencia SÍ pueden ser null
        String textoNulo = null; // Válido
        
        // Imprimir
        System.out.println("Primitivo int: " + numero);
        System.out.println("Referencia String: " + texto);
        System.out.println("Objeto Integer: " + objetoNumero);
        
        // Verificar si es null
        if (textoNulo == null) {
            System.out.println("textoNulo es null");
        }
    }
}
```

---

## Conversión de Tipos

### Conversión implícita (automática)

Ocurre cuando se convierte de un tipo más pequeño a uno más grande. Java lo hace automáticamente.

```java
public classConversionImplicita {
    public static void main(String[] args) {
        // byte -> short -> int -> long -> float -> double
        // char -> int -> long -> float -> double
        
        byte b = 10;
        short s = b;    // byte a short
        int i = s;      // short a int
        long l = i;     // int a long
        float f = l;     // long a float
        double d = f;   // float a double
        
        char c = 'A';
        int desdeChar = c;  // char a int (usa el código Unicode)
        
        System.out.println("byte: " + b);
        System.out.println("double: " + d);
        System.out.println("char a int: " + desdeChar);
    }
}
```

### Conversión explícita (manual)

Se necesita cuando se convierte de un tipo más grande a uno más pequeño. Se usa `()` con el tipo destino.

```java
public classConversionExplicita {
    public static void main(String[] args) {
        double pi = 3.14159;
        
        // double -> float -> long -> int -> short -> byte
        float f = (float) pi;      // 3.14159
        long l = (long) pi;         // 3 (se pierde la parte decimal)
        int i = (int) pi;          // 3
        short s = (short) pi;       // 3
        byte by = (byte) pi;        // 3
        
        // Ejemplo práctico
        double precio = 29.99;
        int precioEntero = (int) precio;  // 29 (sin decimales)
        
        System.out.println("double original: " + pi);
        System.out.println("int convertido: " + i);
        System.out.println("precio entero: " + precioEntero);
    }
}
```

**⚠️ AdVERTENCIA**: La conversión explícita puede perder datos:
```java
double grande = 130.50;
byte pequeno = (byte) grande;  // ¡Resultado inesperado! Se desborda
// 130 está fuera del rango de byte (-128 a 127)
```

### Conversión entre Strings y números

```java
public classConversionStrings {
    public static void main(String[] args) {
        // String a número
        String numStr = "42";
        int numero = Integer.parseInt(numStr);    // 42
        double decimal = Double.parseDouble("3.14"); // 3.14
        
        // Número a String
        int edad = 25;
        String edadStr = Integer.toString(edad);    // "25"
        String edadStr2 = "" + edad;              // "25" (concatenación)
        String edadStr3 = String.valueOf(edad); // "25"
        
        //También con Double
        double precio = 19.99;
        String precioStr = Double.toString(precio); // "19.99"
        
        System.out.println("String a int: " + numero);
        System.out.println("int a String: " + edadStr);
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Datos de una persona

```java
public classDatosPersona {
    public static void main(String[] args) {
        // Variables para almacenar información de una persona
        String nombre = "María García";
        int edad = 28;
        double altura = 1.65;
        boolean esEstudiante = true;
        char genero = 'F';
        
        // Mostrar la información
        System.out.println("=== DATOS DE LA PERSONA ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Altura: " + altura + " metros");
        System.out.println("Género: " + genero);
        System.out.println("Es estudiante: " + esEstudiante);
    }
}
```

### Ejemplo 2: Cálculo de área de un rectángulo

```java
public classAreaRectangulo {
    public static void main(String[] args) {
        // Variables para un rectángulo
        double base = 5.0;
        double altura = 3.0;
        
        // Calcular área (base × altura)
        double area = base * altura;
        
        // Calcular perímetro (2 × (base + altura))
        double perimetro = 2 * (base + altura);
        
        // Mostrar resultados
        System.out.println("=== RECTÁNGULO ===");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);
    }
}
```

### Ejemplo 3: Conversión de temperaturas

```java
public classConversorTemperatura {
    public static void main(String[] args) {
        // Celsius a Fahrenheit: F = (C × 9/5) + 32
        double celsius = 25.0;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        
        // Fahrenheit a Celsius: C = (F - 32) × 5/9
        double fahrenheit2 = 77.0;
        double celsius2 = (fahrenheit2 - 32.0) * 5.0 / 9.0;
        
        // Mostrar resultados
        System.out.println("=== CONVERSOR DE TEMPERATURA ===");
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
        System.out.println(fahrenheit2 + "°F = " + celsius2 + "°C");
    }
}
```

---

## Ejercicios

### Ejercicio 1: Declara variables
Declara las siguientes variables con el tipo correcto:
- Tu edad (número entero)
- Tu nombre completo (texto)
- Si tienes licencia de conducir (verdadero/falso)
- Tu peso en kg (número decimal)
- Tu iniciales (carácter único)

```java
// SOLUCIÓN:
int edad = 25;
String nombre = "Juan Pérez";
boolean tieneLicencia = true;
double peso = 70.5;
char iniciales = 'J';
```

### Ejercicio 2: Calcula el área de un círculo
Crea un programa que calcule el área de un círculo dados su radio.
- Fórmula: área = π × radio²
- Usa radio = 5.0

```java
// PISTA: Usa Math.PI para el valor de π
double radio = 5.0;
double area = Math.PI * radio * radio;
System.out.println("Área: " + area);
```

### Ejercicio 3: Convierte tipos
Dado un double con valor 9.7:
1. Conviértelo a int
2. Conviértelo a String
3. Imprime los tres valores

### Ejercicio 4: Información de un producto
Crea un programa que almacene:
- Nombre del producto (String)
- Precio (double)
- Cantidad en stock (int)
- Disponible para venta (boolean)

Y muestre: "El producto [nombre] cuesta $[precio] y hay [cantidad] unidades disponibles."

### Ejercicio 5: Calcula tu IMC
El Índice de Masa Corporal se calcula así:
- IMC = peso / (altura)²
- peso en kg, altura en metros

Usa tus propios datos y muestra el resultado.

---

## Resumen

- **Variables**: Contenedores para almacenar datos
- **Tipos primitivos**: byte, short, int, long, float, double, boolean, char
- **Tipos de referencia**: String,Integer, etc.
- **Conversión implícita**: Automática (pequeño a grande)
- **Conversión explícita**: Manual con (tipo) (grande a pequeño)

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Operadores](../02-operadores/README.md)** en Java.