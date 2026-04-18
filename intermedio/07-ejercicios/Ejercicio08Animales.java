class Animal {
    protected String nombre;
    
    public Animal(String nombre) {
        this.nombre = nombre;
    }
    
    public void sonido() {
        System.out.println("Sonido");
    }
}

class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }
    
    public void sonido() {
        System.out.println("Guau guau");
    }
}

class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }
    
    public void sonido() {
        System.out.println("Miau");
    }
}

class Pajaro extends Animal {
    public Pajaro(String nombre) {
        super(nombre);
    }
    
    public void sonido() {
        System.out.println("Pio pio");
    }
}

public class Ejercicio08Animales {
    public static void main(String[] args) {
        Animal[] animales = {
            new Perro("Fido"),
            new Gato("Michi"),
            new Pajaro("Piolin")
        };
        
        for (Animal a : animales) {
            System.out.print(a.nombre + ": ");
            a.sonido();
        }
    }
}