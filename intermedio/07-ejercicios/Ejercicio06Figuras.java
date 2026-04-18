abstract class Figura {
    public abstract double area();
}

class Circulo extends Figura {
    private double radio;
    
    public Circulo(double radio) {
        this.radio = radio;
    }
    
    public double area() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Figura {
    private double base, altura;
    
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    
    public double area() {
        return base * altura;
    }
}

class Triangulo extends Figura {
    private double base, altura;
    
    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    
    public double area() {
        return (base * altura) / 2;
    }
}

public class Ejercicio06Figuras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[3];
        figuras[0] = new Circulo(5);
        figuras[1] = new Rectangulo(4, 6);
        figuras[2] = new Triangulo(3, 4);
        
        for (Figura f : figuras) {
            System.out.println("Area: " + f.area());
        }
    }
}