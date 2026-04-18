/**
 * Ejemplo 1: Declaración y uso de variables básicas
 * 
 * Este ejemplo muestra cómo declarar variables de diferentes tipos primitivos
 * y cómo imprimir sus valores en pantalla.
 * 
 * Para ejecutar este programa:
 * 1. Guarda el código en un archivo llamado Ejemplo01Variables.java
 * 2. Compila con: javac Ejemplo01Variables.java
 * 3. Ejecuta con: java Ejemplo01Variables
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01Variables {
    
    /**
     * Método principal - punto de entrada del programa
     * Todo programa Java necesita este método main para ejecutarse
     * 
     * @param args Argumentos de línea de comandos (no los usaremos)
     */
    public static void main(String[] args) {
        
        // ========================================
        // VARIABLES DE TIPO ENTERO
        // ========================================
        
        // int: el tipo más usado para números enteros
        // Rango: -2,147,483,648 a 2,147,483,647
        int cantidad = 100;
        int temperatura = -5;
        int annoActual = 2026;
        
        // byte: para números pequeños (-128 a 127)
        // Útil cuando precisamos ahorrar memoria
        byte edadMinima = 18;
        byte diasLaborales = 5;
        
        // short: números modestos (-32,768 a 32,767)
        short poblacionCiudad = 45000;
        
        // long: números muy grandes
        // NOTA IMPORTANTE: sempre hay que añadir 'L' al final
        long poblacionMundial = 8000000000L;
        long distancia = 9460000000000L;
        
        // ========================================
        // VARIABLES DE TIPO DECIMAL
        // ========================================
        
        // double: número con decimales (precisión doble)
        // Es el más usado para cálculos matemáticos
        double precio = 29.99;
        double altura = 1.75;
        double pi = 3.141592653589793;
        
        // float: número con decimales (precisión simple)
        // NOTA: siempre hay que añadir 'f' o 'F' al final
        float precioFloat = 19.99f;
        float alturaFloat = 1.75f;
        
        // ========================================
        // VARIABLES BOOLEANAS
        // ========================================
        
        // boolean: solo puede tener true (verdadero) o false (falso)
        boolean esMayorDeEdad = true;
        boolean tieneCredito = false;
        boolean estaActivo = true;
        boolean esEstudiante = false;
        
        // ========================================
        // VARIABLE DE CARÁCTER
        // ========================================
        
        // char: almacena un único carácter
        // Se usa con comillas simples ''
        char genero = 'M';
        char inicial = 'A';
        char calificacion = 'A';
        
        // ========================================
        // STRINGS (CADENAS DE TEXTO)
        // ========================================
        
        // String NO es un tipo primitivo, es una clase
        // Se crea con comillas dobles ""
        String nombre = "Juan Pérez";
        String ciudad = "Madrid";
        String vacio = "";  // Cadena vacía (válido)
        // String nulo = null; // Esto es problematico, mejor no usar null aún
        
        // ========================================
        // IMPRIMIR VARIABLES EN PANTALLA
        // ========================================
        
        // System.out.println() imprime y hace salto de línea
        //System.out.println("=== TIPOS PRIMITIVOS ===");
        
        // Imprimir cada tipo
        System.out.println("int - cantidad: " + cantidad);
        System.out.println("int - temperatura: " + temperatura);
        System.out.println("int - año: " + annoActual);
        System.out.println();
        
        System.out.println("byte - edad mínima: " + edadMinima);
        System.out.println("short - población: " + poblacionCiudad);
        System.out.println("long - población mundial: " + poblacionMundial);
        System.out.println();
        
        System.out.println("double - precio: " + precio);
        System.out.println("double - altura: " + altura);
        System.out.println("double - pi: " + pi);
        System.out.println();
        
        System.out.println("float - precio: " + precioFloat);
        System.out.println();
        
        System.out.println("boolean - es mayor de edad: " + esMayorDeEdad);
        System.out.println("boolean - tiene crédito: " + tieneCredito);
        System.out.println();
        
        System.out.println("char - género: " + genero);
        System.out.println("char - inicial: " + inicial);
        System.out.println();
        
        System.out.println("String - nombre: " + nombre);
        System.out.println("String - ciudad: " + ciudad);
        
        // ========================================
        // NOTAS IMPORTANTES
        // ========================================
        
        // 1. Los nombres de variables son CASE-SENSITIVE
        //    edad y Edad son diferentes
        int edad = 25;
        int Edad = 30; // Es una variable diferente
        // System.out.println(edad + " vs " + Edad);
        
        // 2. Una variable debe inicializarse antes de usarse
        int numero;         // Declarada
        numero = 50;        // Inicializada (asignado valor)
        // System.out.println("Número: " + numero);
        
        // 3. Podemos declarar múltiples variables del mismo tipo
        int a = 1, b = 2, c = 3;
        // System.out.println(a + ", " + b + ", " + c);
        
        // 4. Java deduce el tipo automáticamente (desde Java 10)
        //    var numeroAuto = 100; // El compilador deduce que es int
        //    var textoAuto = "Hola"; // El compilador deduce que es String
        
    }
}