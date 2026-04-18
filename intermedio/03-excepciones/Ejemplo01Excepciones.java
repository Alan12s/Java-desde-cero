/**
 * Ejemplo 1: Manejo básico de excepciones
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01Excepciones {
    
    public static void main(String[] args) {
        
        // ========================================
        // try-catch básico
        // ========================================
        
        System.out.println("=== DIVISIÓN SEGURA ===");
        
        int dividendo = 10;
        int divisor = 0;
        
        try {
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero");
            System.out.println("Detalle: " + e.getMessage());
        }
        
        System.out.println("\nEl programa continúa...");
        
        // ========================================
        // try-catch con múltiples casos
        // ========================================
        
        System.out.println("\n=== MÚLTIPLES EXCEPCIONES ===");
        
        String[] nombres = {"Juan", "María"};
        
        try {
            System.out.println(nombres[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de rango");
        } catch (NullPointerException e) {
            System.out.println("Error: Array nulo");
        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }
        
        // ========================================
        // finally - siempre se ejecuta
        // ========================================
        
        System.out.println("\n=== FINALLY ===");
        
        try {
            String texto = "Hola";
            System.out.println("Texto: " + texto.toLowerCase());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Bloque finally ejecutado");
        }
        
        // ========================================
        // throws y throw
        // ========================================
        
        System.out.println("\n=== THROW Y THROWS ===");
        
        try {
            validarEdad(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
    
    // Método que lanza excepción con throws
    public static void validarEdad(int edad) throws IllegalArgumentException {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        System.out.println("Edad válida: " + edad);
    }
}