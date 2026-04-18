public class Ejercicio24Sobrecarga {
    public static void main(String[] args) {
        procesar(5);
        procesar(3.14);
        procesar("Hola");
        procesar(10, 20);
    }
    
    public static void procesar(int valor) {
        System.out.println("Entero: " + valor);
    }
    
    public static void procesar(double valor) {
        System.out.println("Double: " + valor);
    }
    
    public static void procesar(String valor) {
        System.out.println("String: " + valor);
    }
    
    public static void procesar(int a, int b) {
        System.out.println("Dos enteros: " + a + ", " + b);
    }
}