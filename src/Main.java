public class Main {
    public static void main(String[] args) {
        // Crear cuenta con saldo de 500
        CuentaBancaria cuenta = new CuentaBancaria(12345, 500.0, "Andry", "COP");

        // Probar el método retirar
        cuenta.retirar(200); // debería funcionar
        cuenta.retirar(400); // debería decir que no hay suficiente saldo
    }
}
