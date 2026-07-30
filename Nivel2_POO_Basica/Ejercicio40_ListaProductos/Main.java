import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Producto> lista = new ArrayList<>();
        lista.add(new Producto("Teclado", 25.0));
        lista.add(new Producto("Mouse", 15.0));
        lista.add(new Producto("Monitor", 150.0));

        System.out.println("Lista de Productos:");
        for (Producto p : lista) {
            p.mostrarProducto();
        }
    }
}
