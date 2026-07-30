public class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        setNombre(nombre);
        setSalario(salario);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("El salario debe ser mayor a cero.");
        }
        this.salario = salario;
    }

    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre + " - Salario: $" + salario);
    }
}
