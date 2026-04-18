/**
 * Ejemplo 1: Clase Persona con POO
 * 
 * @author Curso Java
 * @version 1.0
 */
public class Ejemplo01ClasePersona {
    
    // ========================================
    // ATRIBUTOS (estado del objeto)
    // ========================================
    
    private String nombre;
    private int edad;
    private double altura;
    private String genero;
    
    // ========================================
    // CONSTRUCTOR sin parámetros
    // ========================================
    
    public Ejemplo01ClasePersona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
        this.altura = 0.0;
        this.genero = "No especificado";
    }
    
    // ========================================
    // CONSTRUCTOR con parámetros
    // ========================================
    
    public Ejemplo01ClasePersona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    // ========================================
    // Constructor completo
    // ========================================
    
    public Ejemplo01ClasePersona(String nombre, int edad, double altura, String genero) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.genero = genero;
    }
    
    // ========================================
    // GETTERS (leer atributos)
    // ========================================
    
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public double getAltura() {
        return altura;
    }
    
    public String getGenero() {
        return genero;
    }
    
    // ========================================
    // SETTERS (modificar atributos)
    // ========================================
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        }
    }
    
    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }
    
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    // ========================================
    // MÉTODOS de comportamiento
    // ========================================
    
    public void saludar() {
        System.out.println("Hola, me llamo " + nombre + " y tengo " + edad + " años");
    }
    
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
    
    public void cumplirAnos() {
        edad++;
    }
    
    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + 
               ", altura=" + altura + ", genero='" + genero + "'}";
    }
    
    // ========================================
    // MAIN para probar
    // ========================================
    
    public static void main(String[] args) {
        
        // Crear objeto con constructor vacío
        Ejemplo01ClasePersona p1 = new Ejemplo01ClasePersona();
        
        // Crear objeto con constructor de 2 parámetros
        Ejemplo01ClasePersona p2 = new Ejemplo01ClasePersona("Juan", 25);
        
        // Crear objeto con constructor completo
        Ejemplo01ClasePersona p3 = new Ejemplo01ClasePersona("María", 30, 1.65, "F");
        
        // Usar los objetos
        p1.saludar();
        p2.saludar();
        p3.saludar();
        
        // Usar getters
        System.out.println("\nNombre de p3: " + p3.getNombre());
        System.out.println("Edad de p2: " + p2.getEdad());
        
        // Usar setter
        p1.setNombre("Pedro");
        p1.setEdad(35);
        p1.saludar();
        
        // Usar método booleano
        if (p2.esMayorDeEdad()) {
            System.out.println(p2.getNombre() + " es mayor de edad");
        }
        
        // Usar toString
        System.out.println("\n" + p3);
    }
}