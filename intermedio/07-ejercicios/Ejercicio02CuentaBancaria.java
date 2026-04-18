class CuentaBancaria {
    private String numeroCuenta;
    private double saldo;
    private String titular;
    
    public CuentaBancaria(String numero, String titular) {
        this.numeroCuenta = numero;
        this.titular = titular;
        this.saldo = 0;
    }
    
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depositado: " + cantidad);
        }
    }
    
    public boolean extraer(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Extraido: " + cantidad);
            return true;
        }
        System.out.println("No se puede extraer");
        return false;
    }
    
    public void consultarSaldo() {
        System.out.println("Saldo: " + saldo);
    }
    
    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }
}

public class Ejercicio02CuentaBancaria {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("123456", "Juan");
        cuenta.depositar(1000);
        cuenta.consultarSaldo();
        cuenta.extraer(300);
        cuenta.consultarSaldo();
    }
}