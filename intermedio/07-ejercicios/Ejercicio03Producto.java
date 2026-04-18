class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public double getPrecioConDescuento() {
        if (stock > 50) {
            return precio * 0.9;
        }
        return precio;
    }
    
    public void mostrar() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + getPrecioConDescuento());
    }
}

public class Ejercicio03Producto {
    public static void main(String[] args) {
        Producto p = new Producto("P001", "Laptop", 1000, 60);
        p.mostrar();
    }
}