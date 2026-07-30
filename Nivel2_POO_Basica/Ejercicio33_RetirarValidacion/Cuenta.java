public class Cuenta {
    private double saldo;

    public void depositar(double monto) {
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto > saldo) {
            System.out.println("Saldo insuficiente para retirar " + monto);
        } else {
            saldo -= monto;
        }
    }
}
