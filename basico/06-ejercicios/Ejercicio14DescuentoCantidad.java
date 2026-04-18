public class Ejercicio14DescuentoCantidad {
    public static void main(String[] args) {
        int cantidad = 25;
        double precioUnitario = 10.0;
        double descuento = 0;
        
        if (cantidad > 50) {
            descuento = 0.30;
        } else if (cantidad > 30) {
            descuento = 0.20;
        } else if (cantidad > 10) {
            descuento = 0.10;
        }
        
        double total = cantidad * precioUnitario * (1 - descuento);
        System.out.println("Descuento: " + (descuento * 100) + "%");
        System.out.println("Total: $" + total);
    }
}