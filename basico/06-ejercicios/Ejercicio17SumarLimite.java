public class Ejercicio17SumarLimite {
    public static void main(String[] args) {
        int suma = 0;
        int numero = 1;
        
        while (suma < 100) {
            suma += numero;
            numero++;
        }
        
        System.out.println("La suma llego a: " + suma);
    }
}