/**
 * Ejemplo 1: Operadores aritméticos básicos
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01Operadores {
    
    public static void main(String[] args) {
        
        int a = 15;
        int b = 4;
        
        // Suma (+)
        int suma = a + b;            // 19
        System.out.println("Suma: " + suma);
        
        // Resta (-)
        int resta = a - b;           // 11
        System.out.println("Resta: " + resta);
        
        // Multiplicación (*)
        int multiplicacion = a * b;   // 60
        System.out.println("Multiplicación: " + multiplicacion);
        
        // División (/) - Descarta el resto en enteros
        int division = a / b;        // 3
        System.out.println("División entera: " + division);
        
        // Módulo (%) - El resto de la división
        int modulo = a % b;          // 3 (15 = 4*3 + 3)
        System.out.println("Módulo: " + modulo);
        
        // División con decimales
        double divisionDecimal = (double) a / b;  // 3.75
        System.out.println("División decimal: " + divisionDecimal);
        
        // Usando Math para operaciones avanzadas
        System.out.println();
        System.out.println("=== MATH ===");
        System.out.println("Math.pow(2, 3): " + Math.pow(2, 3));  // 8
        System.out.println("Math.sqrt(16): " + Math.sqrt(16));    // 4
        System.out.println("Math.abs(-5): " + Math.abs(-5));        // 5
        System.out.println("Math.max(5, 8): " + Math.max(5, 8)); // 8
        System.out.println("Math.min(5, 8): " + Math.min(5, 8)); // 5
        System.out.println("Math.round(3.7): " + Math.round(3.7)); // 4
    }
}