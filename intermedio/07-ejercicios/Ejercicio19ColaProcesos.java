import java.util.LinkedList;
import java.util.Queue;

public class Ejercicio19ColaProcesos {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();
        
        cola.add("Proceso 1");
        cola.add("Proceso 2");
        cola.add("Proceso 3");
        
        System.out.println("Cola: " + cola);
        System.out.println("Primero: " + cola.peek());
        
        cola.remove();
        System.out.println("Despues de atender: " + cola);
    }
}