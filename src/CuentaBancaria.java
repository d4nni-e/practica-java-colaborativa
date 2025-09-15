public class CuentaBancaria {
    // Atributos
    private long numeroCuenta;
    private String titular;
    private double saldo;
    private String tipoMoneda;

    // Constructor
    public CuentaBancaria(long numeroCuenta, double saldo, String titular, String tipoMoneda) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.tipoMoneda = tipoMoneda;
    }

    // Método para retirar dinero
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo = saldo - cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: " + saldo + " " + tipoMoneda);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
    }
}

