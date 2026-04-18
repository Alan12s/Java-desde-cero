import java.util.ArrayList;

class Persona {
    private String nombre;
    private int edad;
    
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}

public class Ejercicio18ArrayListPersonas {
    public static void main(String[] args) {
        ArrayList<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Juan", 25));
        personas.add(new Persona("Maria", 30));
        personas.add(new Persona("Pedro", 28));
        
        for (Persona p : personas) {
            System.out.println(p);
        }
    }
}