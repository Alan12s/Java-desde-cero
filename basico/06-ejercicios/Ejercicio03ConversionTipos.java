public class Ejercicio03ConversionTipos {
    public static void main(String[] args) {
        double original = 9.7;
        int aInt = (int) original;
        String aString = Double.toString(original);
        
        System.out.println("double: " + original);
        System.out.println("int: " + aInt);
        System.out.println("String: " + aString);
    }
}