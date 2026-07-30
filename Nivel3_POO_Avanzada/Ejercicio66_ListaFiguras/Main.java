import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 66: Lista de Figuras ---");
        ArrayList<Figura> figuras = new ArrayList<>();
        
        figuras.add(new Cuadrado(5.0));
        figuras.add(new Circulo(3.0));
        figuras.add(new Cuadrado(2.5));
        
        System.out.println("Se agregaron " + figuras.size() + " figuras a la lista.");
    }
}
