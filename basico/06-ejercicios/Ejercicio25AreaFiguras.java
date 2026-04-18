public class Ejercicio25AreaFiguras {
    public static void main(String[] args) {
        System.out.println("Circulo (radio 5): " + areaCirculo(5));
        System.out.println("Rectangulo (base 4, altura 6): " + areaRectangulo(4, 6));
        System.out.println("Triangulo (base 3, altura 4): " + areaTriangulo(3, 4));
    }
    
    public static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }
    
    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }
    
    public static double areaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }
}