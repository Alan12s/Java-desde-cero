public class Ejercicio05IMC {
    public static void main(String[] args) {
        double peso = 70.0;
        double altura = 1.75;
        double imc = peso / (altura * altura);
        
        System.out.println("Tu IMC es: " + imc);
        if (imc < 18.5) {
            System.out.println("Bajo peso");
        } else if (imc < 25) {
            System.out.println("Peso normal");
        } else if (imc < 30) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidad");
        }
    }
}