public class Ejercicio12NullPointer {
    public static void main(String[] args) {
        String texto = null;
        
        try {
            System.out.println("Length: " + texto.length());
        } catch (NullPointerException e) {
            System.out.println("Error: Referencia nula");
        }
    }
}