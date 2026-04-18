class Calculadora {
    private double memoria = 0;
    
    public double sumar(double a, double b) {
        memoria = a + b;
        return memoria;
    }
    
    public double restar(double a, double b) {
        memoria = a - b;
        return memoria;
    }
    
    public double multiplicar(double a, double b) {
        memoria = a * b;
        return memoria;
    }
    
    public double dividir(double a, double b) {
        if (b != 0) {
            memoria = a / b;
        }
        return memoria;
    }
    
    public double getMemoria() { return memoria; }
    
    public void clear() {
        memoria = 0;
    }
}

public class Ejercicio05CalculadoraPOO {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("10 + 5 = " + calc.sumar(10, 5));
        System.out.println("20 - 8 = " + calc.restar(20, 8));
        calc.clear();
        System.out.println("Despues de clear: " + calc.getMemoria());
    }
}