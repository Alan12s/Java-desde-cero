public class Ejercicio13CalculadoraSwitch {
    public static void main(String[] args) {
        int opcion = 1;
        int a = 10, b = 5;
        
        switch (opcion) {
            case 1:
                System.out.println("Suma: " + (a + b));
                break;
            case 2:
                System.out.println("Resta: " + (a - b));
                break;
            case 3:
                System.out.println("Multiplicacion: " + (a * b));
                break;
            case 4:
                System.out.println("Division: " + (a / b));
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
}