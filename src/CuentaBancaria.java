package PACKAGE_NAME;

public class CuentaBancaria {
    private long numeroCuenta;
    private String titular;
    private double saldo;
    private String tipoMoneda;

    public CuentaBancaria() {
    }

    public CuentaBancaria(long numeroCuenta, double saldo, String titular, String tipoMoneda) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.tipoMoneda = tipoMoneda;
    }

    // natalia: método consultarSaldo
    public void consultarSaldo() {
        System.out.println("El saldo actual de la cuenta es: " + saldo + " " + tipoMoneda);
    }
}
