import java.util.HashMap;

public class Ejercicio16HashMapPrecios {
    public static void main(String[] args) {
        HashMap<String, Double> precios = new HashMap<>();
        precios.put("Laptop", 999.99);
        precios.put("Telefono", 499.99);
        precios.put("Tablet", 299.99);
        
        System.out.println("Precio Laptop: " + precios.get("Laptop"));
        System.out.println("Todos los precios: " + precios);
    }
}