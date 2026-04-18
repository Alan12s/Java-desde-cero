class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}

public class Ejercicio14ExcepcionPersonalizada {
    public static void verificarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 150) {
            throw new EdadInvalidaException("Edad invalida: " + edad);
        }
    }
    
    public static void main(String[] args) {
        try {
            verificarEdad(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}