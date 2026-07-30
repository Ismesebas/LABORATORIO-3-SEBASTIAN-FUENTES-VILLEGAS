public class Main {
    public static void main(String[] args) {
        Persona p = new Persona();
        p.setNombre("Ana");
        try {
            p.setEdad(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}
