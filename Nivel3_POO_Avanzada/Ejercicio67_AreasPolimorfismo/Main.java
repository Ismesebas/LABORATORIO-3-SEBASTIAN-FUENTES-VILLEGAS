import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 67: Áreas con Polimorfismo ---");
        ArrayList<Figura> figuras = new ArrayList<>();
        
        figuras.add(new Cuadrado(4.0));
        figuras.add(new Circulo(2.5));
        figuras.add(new Triangulo(3.0, 5.0));
        
        for (int i = 0; i < figuras.size(); i++) {
            System.out.println("Área de la figura " + (i + 1) + ": " + figuras.get(i).area());
        }
    }
}
