class Empleado {
    protected String nombre;
    protected double salario;
    
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }
    
    public void mostrar() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
    }
}

class Gerente extends Empleado {
    private String departamento;
    
    public Gerente(String nombre, double salario, String depto) {
        super(nombre, salario);
        this.departamento = depto;
    }
    
    public void mostrar() {
        super.mostrar();
        System.out.println("Depto: " + departamento);
    }
}

class Vendedor extends Empleado {
    private double comision;
    
    public Vendedor(String nombre, double salario, double comision) {
        super(nombre, salario);
        this.comision = comision;
    }
    
    public double getSalarioTotal() {
        return salario + comision;
    }
}

public class Ejercicio07Empleados {
    public static void main(String[] args) {
        Empleado e = new Empleado("Juan", 1000);
        Gerente g = new Gerente("Maria", 2000, "Ventas");
        Vendedor v = new Vendedor("Pedro", 800, 200);
        
        e.mostrar();
        g.mostrar();
        System.out.println("Vendedor total: " + v.getSalarioTotal());
    }
}