/**
 * Ejemplo 1: Ciclos básicos en Java
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01Ciclos {
    
    public static void main(String[] args) {
        
        // ========================================
        // CICLO FOR: Contar de 1 a 5
        // ========================================
        
        System.out.println("=== FOR: Contar 1-5 ===");
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Número: " + i);
        }
        
        // ========================================
        // CICLO FOR: Contar en reversa
        // ========================================
        
        System.out.println("\n=== FOR: Reversa 5-1 ===");
        
        for (int i = 5; i >= 1; i--) {
            System.out.println("Número: " + i);
        }
        
        // ========================================
        // CICLO FOR: De 2 en 2
        // ========================================
        
        System.out.println("\n=== FOR: Pares 2-10 ===");
        
        for (int i = 2; i <= 10; i += 2) {
            System.out.println("Número: " + i);
        }
        
        // ========================================
        // CICLO WHILE
        // ========================================
        
        System.out.println("\n=== WHILE ===");
        
        int contador = 1;
        
        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++;  // IMPORTANTE: incrementar para que termine
        }
        
        // ========================================
        // CICLO DO-WHILE (siempre ejecuta al menos 1 vez)
        // ========================================
        
        System.out.println("\n=== DO-WHILE ===");
        
        int x = 1;
        
        do {
            System.out.println("x = " + x);
            x++;
        } while (x <= 5);
        
    }
}