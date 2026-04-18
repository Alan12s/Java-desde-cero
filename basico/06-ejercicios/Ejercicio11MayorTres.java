public class Ejercicio11MayorTres {
    public static void main(String[] args) {
        int a = 10, b = 25, c = 15;
        int mayor;
        
        if (a > b && a > c) {
            mayor = a;
        } else if (b > c) {
            mayor = b;
        } else {
            mayor = c;
        }
        
        System.out.println("Mayor: " + mayor);
    }
}