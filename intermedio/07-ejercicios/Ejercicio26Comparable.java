import java.util.ArrayList;
import java.util.Collections;

class Persona implements Comparable<Persona> {
    private String nombre;
    private int edad;
    
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public int compareTo(Persona otra) {
        return this.edad - otra.edad;
    }
    
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}

public class Ejercicio26Comparable {
    public static void main(String[] args) {
        ArrayList<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Juan", 25));
        personas.add(new Persona("Maria", 30));
        personas.add(new Persona("Pedro", 20));
        
        Collections.sort(personas);
        System.out.println("Ordenados por edad: " + personas);
    }
}