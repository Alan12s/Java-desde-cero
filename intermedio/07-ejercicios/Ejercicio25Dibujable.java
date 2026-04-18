interface Dibujable {
    void dibujar();
}

class Circulo implements Dibujable {
    public void dibujar() {
        System.out.println("Drawing circle");
    }
}

class Rectangulo implements Dibujable {
    public void dibujar() {
        System.out.println("Drawing rectangle");
    }
}

public class Ejercicio25Dibujable {
    public static void main(String[] args) {
        Dibujable[] figuras = {
            new Circulo(),
            new Rectangulo()
        };
        
        for (Dibujable d : figuras) {
            d.dibujar();
        }
    }
}