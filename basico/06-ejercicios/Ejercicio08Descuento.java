public class Ejercicio08Descuento {
    public static void main(String[] args) {
        boolean tieneMembresia = true;
        double compra = 150;
        
        boolean aplicaDescuento = tieneMembresia && compra > 100;
        System.out.println("Aplica descuento: " + aplicaDescuento);
    }
}