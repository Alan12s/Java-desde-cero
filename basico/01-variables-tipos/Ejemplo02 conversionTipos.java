/**
 * Ejemplo 2: Conversión entre tipos de datos
 * 
 * Este ejemplo muestra cómo convertir entre diferentes tipos de datos
 * en Java: implícita (automática) y explícita (manual).
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo02conversionTipos {
    
    public static void main(String[] args) {
        
        System.out.println("=== CONVERSIÓN IMPLÍCITA (AUTOMÁTICA) ===");
        System.out.println("Ocurre cuando se convierte de tipo pequeño a grande");
        System.out.println();
        
        // byte -> short -> int -> long -> float -> double
        // Java hace estas conversiones automáticamente
        
        byte byteNum = 10;
        short shortNum = byteNum;    // byte a short
        int intNum = shortNum;       // short a int
        long longNum = intNum;       // int a long
        float floatNum = longNum;    // long a float
        double doubleNum = floatNum; // float a double
        
        System.out.println("byteNum: " + byteNum);
        System.out.println("doubleNum: " + doubleNum);
        System.out.println();
        
        // char -> int también es implícita
        char letra = 'A';
        int codigoUnicode = letra; // Obtiene el código Unicode (65)
        System.out.println("letra 'A' en Unicode: " + codigoUnicode);
        System.out.println();
        
        System.out.println("=== CONVERSIÓN EXPLÍCITA (MANUAL) ===");
        System.out.println("Se usa cuando se convierte de tipo grande a pequeño");
        System.out.println("Se puede perder información!");
        System.out.println();
        
        // double -> float -> long -> int -> short -> byte
        double grande = 9.7;
        
        float floatConv = (float) grande;   // double a float
        long longConv = (long) grande;   // double a long (pierde decimales)
        int intConv = (int) grande;      // double a int (pierde decimales)
        short shortConv = (short) grande; // double a short
        byte byteConv = (byte) grande;    // double a byte
        
        System.out.println("Original (double): " + grande);
        System.out.println("Convertido a int: " + intConv);
        System.out.println();
        
        // Ejemplo práctico: obtener parte entera de precio
        double precio = 29.99;
        int precioEntero = (int) precio; // 29
        System.out.println("Precio: " + precio);
        System.out.println("Precio entero: " + precioEntero);
        System.out.println();
        
        System.out.println("=== CONVERSIÓN STRING <-> NÚMERO ===");
        System.out.println();
        
        // String a número (usando métodos de las clases wrapper)
        String numeroStr = "42";
        int numero = Integer.parseInt(numeroStr);    // String a int
        double decimal = Double.parseDouble("3.14");  // String a double
        
        System.out.println("String a int: " + numero);
        System.out.println("String a double: " + decimal);
        System.out.println();
        
        // Número a String
        int edad = 25;
        double altura = 1.75;
        
        String edadStr = Integer.toString(edad);      // int a String
        String alturaStr = Double.toString(altura);  // double a String
        String edadStr2 = "" + edad;              //Otra forma: concatenación
        String alturaStr2 = String.valueOf(altura);// Tercera forma: valueOf
        
        System.out.println("int a String: " + edadStr);
        System.out.println("double a String: " + alturaStr);
        System.out.println();
        
        System.out.println("=== OPERACIONES CON TIPOS MIXTOS ===");
        System.out.println();
        
        // Cuando hay tipos mixtos, Java promueve al tipo más grande
        int entero = 10;
        double decimal2 = 5.5;
        
        double resultado = entero + decimal2; // int se convierte a double
        System.out.println("10 + 5.5 = " + resultado);
        
        // Si queremos que el resultado sea int, debemos convertir
        int resultado2 = entero + (int) decimal2; // 10 + 5 = 15
        System.out.println("10 + 5 = " + resultado2);
        
    }
}