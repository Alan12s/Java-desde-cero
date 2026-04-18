/**
 * Ejemplo 1: Funciones y Métodos básicos
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01Funciones {
    
    // ========================================
    // Método sin retorno - void
    // ========================================
    
    public static void saludar() {
        System.out.println("¡Hola! Bienvenido al curso");
    }
    
    // ========================================
    // Método con un parámetro
    // ========================================
    
    public static void saludarPersona(String nombre) {
        System.out.println("¡Hola " + nombre + "!");
    }
    
    // ========================================
    // Método con retorno - int
    // ========================================
    
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    // ========================================
    // Método con varios parámetros
    // ========================================
    
    public static int sumarTres(int a, int b, int c) {
        return a + b + c;
    }
    
    // ========================================
    // Método con retorno double
    // ========================================
    
    public static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }
    
    // ========================================
    // Método con retorno boolean
    // ========================================
    
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    // ========================================
    // Método con retorno String
    // ========================================
    
    public static String obtenerMensaje(String nombre, int edad) {
        return nombre + " tiene " + edad + " años";
    }
    
    // ========================================
    // Main - punto de entrada
    // ========================================
    
    public static void main(String[] args) {
        
        // Llamar método sin retorno
        saludar();
        
        // Llamar método con parámetro
        saludarPersona("Juan");
        
        // Llamar método con retorno
        int resultado = sumar(5, 3);
        System.out.println("5 + 3 = " + resultado);
        
        // Llamar método con varios parámetros
        System.out.println("Suma de 3: " + sumarTres(1, 2, 3));
        
        // Llamar método con retorno double
        System.out.println("Área círculo r=3: " + areaCirculo(3));
        
        // Llamar método con retorno boolean
        System.out.println("¿4 es par? " + esPar(4));
        System.out.println("¿5 es par? " + esPar(5));
        
        // Llamar método con Strings
        System.out.println(obtenerMensaje("María", 25));
        
    }
}