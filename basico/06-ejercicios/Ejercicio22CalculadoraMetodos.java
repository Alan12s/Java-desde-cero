public class Ejercicio22CalculadoraMetodos {
    public static void main(String[] args) {
        System.out.println("Suma: " + sumar(10, 5));
        System.out.println("Resta: " + restar(10, 5));
        System.out.println("Multiplicacion: " + multiplicar(10, 5));
        System.out.println("Division: " + dividir(10, 5));
    }
    
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    public static int restar(int a, int b) {
        return a - b;
    }
    
    public static int multiplicar(int a, int b) {
        return a * b;
    }
    
    public static double dividir(double a, double b) {
        return a / b;
    }
}