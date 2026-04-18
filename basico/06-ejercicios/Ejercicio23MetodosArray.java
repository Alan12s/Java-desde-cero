public class Ejercicio23MetodosArray {
    public static void main(String[] args) {
        int[] pares = obtenerPares(5);
        System.out.println("Pares: ");
        for (int i = 0; i < pares.length; i++) {
            System.out.println(pares[i]);
        }
        
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Suma del array: " + sumarArray(numeros));
    }
    
    public static int[] obtenerPares(int cantidad) {
        int[] pares = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            pares[i] = (i + 1) * 2;
        }
        return pares;
    }
    
    public static int sumarArray(int[] numeros) {
        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        return suma;
    }
}