public class Ejercicio13NumberFormat {
    public static void main(String[] args) {
        String texto = "abc123";
        
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Numero: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: Formato de numero invalido");
        }
    }
}