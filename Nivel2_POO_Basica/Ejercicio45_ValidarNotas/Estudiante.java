import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private ArrayList<Double> notas;

    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.notas = new ArrayList<>();
    }

    public void agregarNota(double nota) {
        if (nota < 0 || nota > 100) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 100.");
        }
        notas.add(nota);
    }

    public double calcularPromedio() {
        if (notas.isEmpty()) return 0;
        double suma = 0;
        for (double nota : notas) suma += nota;
        return suma / notas.size();
    }

    public void mostrarResultado() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Notas: " + notas);
        System.out.println("Promedio: " + calcularPromedio());
    }
}
