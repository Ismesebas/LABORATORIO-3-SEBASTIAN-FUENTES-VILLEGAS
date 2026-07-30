public class Main {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Lucia");
        e.agregarNota(95);
        try {
            e.agregarNota(105);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        e.mostrarResultado();
    }
}
