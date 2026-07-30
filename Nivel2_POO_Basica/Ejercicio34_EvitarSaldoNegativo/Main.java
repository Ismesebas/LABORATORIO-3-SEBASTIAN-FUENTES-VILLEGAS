public class Main {
    public static void main(String[] args) {
        Cuenta c = new Cuenta();
        c.depositar(200);
        try {
            c.retirar(300);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
