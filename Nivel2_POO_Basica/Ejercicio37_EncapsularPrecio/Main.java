public class Main {
    public static void main(String[] args) {
        Producto p = new Producto();
        p.setNombre("Libro");
        p.setPrecio(15.99);
        System.out.println("Producto: " + p.getNombre() + ", Precio: " + p.getPrecio());
    }
}
