/**
 * Ejemplo 1: Sentencia if-else básica
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01IfElse {
    
    public static void main(String[] args) {
        
        // ========================================
        // IF SIMPLE
        // ========================================
        
        int edad = 18;
        
        // if simple - solo ejecuta si la condición es true
        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }
        
        System.out.println("Programa terminado");
        
        // ========================================
        // IF-ELSE
        // ========================================
        
        int temperatura = 25;
        
        if (temperatura > 30) {
            System.out.println("Hace calor");
        } else {
            System.out.println("Temperatura normal");
        }
        
        // ========================================
        // IF-ELSE IF-ELSE
        // ========================================
        
        int nota = 85;
        
        if (nota >= 90) {
            System.out.println("Excelente: A");
        } else if (nota >= 80) {
            System.out.println("Muy bien: B");
        } else if (nota >= 70) {
            System.out.println("Bien: C");
        } else if (nota >= 60) {
            System.out.println("Aprobado: D");
        } else {
            System.out.println("Reprobado: F");
        }
        
        // ========================================
        // CONDICIONES COMPUESTAS
        // ========================================
        
        int edad2 = 20;
        boolean tieneCredito = true;
        boolean tieneTrabajo = false;
        
        // AND (&&) - ambas condiciones deben ser true
        if (edad2 >= 18 && tieneCredito) {
            System.out.println("Otorgar crédito");
        }
        
        // OR (||) - al menos una debe ser true
        if (tieneCredito || tieneTrabajo) {
            System.out.println("Tiene ingresos");
        }
        
        // NOT (!) - invierte la condición
        if (!tieneCredito) {
            System.out.println("Sin crédito");
        }
        
        // ========================================
        // OPERADOR TERNARIO
        // ========================================
        
        int numero = 7;
        
        // forma básica
        String resultado = (numero % 2 == 0) ? "Par" : "Impar";
        System.out.println(numero + " es " + resultado);
        
        // con números
        int a = 10, b = 5;
        int mayor = (a > b) ? a : b;
        System.out.println("El mayor es: " + mayor);
        
    }
}