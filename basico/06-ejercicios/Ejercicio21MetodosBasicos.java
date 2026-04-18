public class Ejercicio21MetodosBasicos {
    public static void main(String[] args) {
        imprimirHola();
        imprimirNombre("Juan");
        System.out.println("Edad: " + obtenerEdad());
    }
    
    public static void imprimirHola() {
        System.out.println("Hola");
    }
    
    public static void imprimirNombre(String nombre) {
        System.out.println("Hola " + nombre);
    }
    
    public static int obtenerEdad() {
        return 25;
    }
}