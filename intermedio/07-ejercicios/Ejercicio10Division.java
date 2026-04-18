public class Ejercicio10Division {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        
        try {
            int resultado = a / b;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division por cero");
        }
    }
}