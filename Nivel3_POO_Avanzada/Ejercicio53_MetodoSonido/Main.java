public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 53: Método Sonido ---");
        Animal animal = new Animal("Generico", 5);
        animal.sonido();
        
        Perro perro = new Perro("Fido", 3, "Labrador");
        perro.sonido();
    }
}
