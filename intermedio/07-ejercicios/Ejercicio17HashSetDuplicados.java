import java.util.HashSet;

public class Ejercicio17HashSetDuplicados {
    public static void main(String[] args) {
        HashSet<Integer> numeros = new HashSet<>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(2);
        numeros.add(3);
        numeros.add(3);
        numeros.add(3);
        
        System.out.println("Sin duplicados: " + numeros);
        System.out.println("Cantidad: " + numeros.size());
    }
}