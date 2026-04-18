public class Ejercicio11ArrayIndex {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};
        
        try {
            System.out.println("Elemento: " + numeros[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Indice fuera del array");
        }
    }
}