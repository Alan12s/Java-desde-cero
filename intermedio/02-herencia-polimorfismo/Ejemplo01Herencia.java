/**
 * Ejemplo 1: Herencia básica - Persona y Empleado
 * 
 * @author Curso Java
 * @version 1.0
 */

// Clase padre (superclase)
class Persona {
    protected String nombre;
    protected int edad;
    
    public Persona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
    }
    
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
}

// Clase hija (subclase) - hereda de Persona
class Empleado extends Persona {
    private double salario;
    private String departamento;
    
    public Empleado() {
        super();  // Llamar constructor de Persona
        this.salario = 0;
        this.departamento = "Sin asignar";
    }
    
    public Empleado(String nombre, int edad, double salario) {
        super(nombre, edad);  // Llama Persona(nombre, edad)
        this.salario = salario;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public void trabajar() {
        System.out.println(nombre + " está trabajando");
    }
    
    // Sobreescribir método saludar()
    @Override
    public void saludar() {
        System.out.println("Hola, soy " + nombre + " y trabajo en " + departamento);
    }
}

// Clase main para probar
public class Ejemplo01Herencia {
    
    public static void main(String[] args) {
        
        // Crear objeto Persona
        System.out.println("=== PERSONA ===");
        Persona p1 = new Persona("Juan", 30);
        p1.saludar();
        System.out.println("Edad: " + p1.getEdad());
        
        // Crear objeto Empleado
        System.out.println("\n=== EMPLEADO ===");
        Empleado e1 = new Empleado("María", 28, 50000);
        e1.saludar();  // Método sobreescrito
        System.out.println("Nombre: " + e1.getNombre());
        System.out.println("Edad: " + e1.getEdad());
        System.out.println("Salario: $" + e1.getSalario());
        e1.trabajar();
        
        // Polimorfismo - tratar Empleado como Persona
        System.out.println("\n=== POLIMORFISMO ===");
        Persona p2 = new Empleado("Pedro", 35, 60000);
        p2.saludar();  // Usa el método de Empleado
        
        // instanceof - verificar tipo
        System.out.println("\n=== instanceof ===");
        System.out.println("e1 es Persona: " + (e1 instanceof Persona));
        System.out.println("e1 es Empleado: " + (e1 instanceof Empleado));
    }
}