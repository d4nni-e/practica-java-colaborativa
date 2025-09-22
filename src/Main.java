public class Main {
    public static void main(String[] args) {
        // Crear una cuenta con saldo inicial
        CuentaBancaria cuenta = new CuentaBancaria(12345, 5000.0, "Natalia", "COP");

        // Usar tu método consultarSaldo
        cuenta.consultarSaldo();
    }
}
