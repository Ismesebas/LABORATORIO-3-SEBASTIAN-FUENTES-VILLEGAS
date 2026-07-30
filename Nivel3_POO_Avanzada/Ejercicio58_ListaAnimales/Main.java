import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 58: Lista de Animales ---");
        ArrayList<Animal> animales = new ArrayList<>();
        
        animales.add(new Perro("Boby", 3, "Chihuahua"));
        animales.add(new Gato("Garfield", 5));
        animales.add(new Animal("Generico", 1));
        
        System.out.println("Se ha creado una lista con " + animales.size() + " animales.");
    }
}
