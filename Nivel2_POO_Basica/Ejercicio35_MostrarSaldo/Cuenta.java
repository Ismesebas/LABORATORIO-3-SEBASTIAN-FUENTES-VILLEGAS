public class Cuenta {
    private double saldo;

    public void depositar(double monto) {
        if (monto < 0) throw new IllegalArgumentException("Monto a depositar debe ser positivo.");
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto < 0) throw new IllegalArgumentException("Monto a retirar debe ser positivo.");
        if (saldo - monto < 0) {
            throw new IllegalStateException("El saldo no puede ser negativo.");
        }
        saldo -= monto;
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual: $" + saldo);
    }
}
