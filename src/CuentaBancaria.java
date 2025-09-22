public class CuentaBancaria {
    private long numeroCuenta;
    private String titular;
    private double saldo;
    private String tipoMoneda;
    private double balance;

    public CuentaBancaria(){

    }

    public CuentaBancaria(long numeroCuenta, double saldo, String titular, String tipoMoneda) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.tipoMoneda = tipoMoneda;
    }

    public void depositar(double cantidad){
        if(cantidad>0){
            saldo += cantidad;
            String cantidadStr = titular + " asociado con el numero de cuenta " + numeroCuenta +
                    "\nsu deposito ha sido realizado, \ncantidad :  " + cantidad + "mil" + " con tipo moneda " + tipoMoneda +
                    "\nsaldo actualizado : " + saldo;

            JOptionPane.showMessageDialog(null,cantidadStr);

        }
}

