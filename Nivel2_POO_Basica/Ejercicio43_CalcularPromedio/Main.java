public class Main {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Ana");
        e.agregarNota(90);
        e.agregarNota(80);
        System.out.println("Promedio: " + e.calcularPromedio());
    }
}
