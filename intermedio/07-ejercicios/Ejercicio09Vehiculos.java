class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;
    
    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }
    
    public void mostrar() {
        System.out.println(marca + " " + modelo + " (" + anio + ")");
    }
}

class Coche extends Vehiculo {
    private int puertas;
    
    public Coche(String marca, String modelo, int anio, int puertas) {
        super(marca, modelo, anio);
        this.puertas = puertas;
    }
    
    public void mostrar() {
        super.mostrar();
        System.out.println("Puertas: " + puertas);
    }
}

class Moto extends Vehiculo {
    private int cilindrada;
    
    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }
    
    public void mostrar() {
        super.mostrar();
        System.out.println("Cilindrada: " + cilindrada + "cc");
    }
}

public class Ejercicio09Vehiculos {
    public static void main(String[] args) {
        Coche coche = new Coche("Toyota", "Corolla", 2023, 4);
        Moto moto = new Moto("Yamaha", "R1", 2022, 1000);
        
        coche.mostrar();
        moto.mostrar();
    }
}