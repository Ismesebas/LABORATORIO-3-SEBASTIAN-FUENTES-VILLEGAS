public class Main {
    public static void main(String[] args) {
        Persona p = new Persona();
        p.setNombre("Juan");
        p.setEdad(25);
        System.out.println("Nombre: " + p.getNombre() + ", Edad: " + p.getEdad());
    }
}
