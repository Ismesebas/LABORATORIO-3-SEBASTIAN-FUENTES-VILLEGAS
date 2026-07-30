public class Main {
    public static void main(String[] args) {
        Producto p = new Producto();
        p.setNombre("Lápiz");
        try {
            p.setPrecio(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validación: " + e.getMessage());
        }
    }
}
