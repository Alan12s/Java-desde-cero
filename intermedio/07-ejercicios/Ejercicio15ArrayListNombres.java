import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio15ArrayListNombres {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Pedro");
        nombres.add("Maria");
        
        Collections.sort(nombres);
        System.out.println("Nombres ordenados: " + nombres);
    }
}