public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 55: Crear Objeto y Probar ---");
        Animal animal = new Animal("Cualquiera", 2);
        Perro perro1 = new Perro("Max", 3, "Poodle");
        Animal perro2 = new Perro("Rocky", 5, "Bulldog");
        
        System.out.println("Probando animal:");
        animal.mostrarInfo();
        animal.sonido();
        
        System.out.println("\nProbando perro1 (Referencia Perro):");
        perro1.mostrarInfo();
        perro1.sonido();
        
        System.out.println("\nProbando perro2 (Referencia Animal):");
        perro2.mostrarInfo();
        perro2.sonido();
    }
}
