import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Raul", 2800));
        empleados.add(new Empleado("Sofia", 3200));
        empleados.add(new Empleado("Diana", 4000));

        System.out.println("Lista de Empleados:");
        for (Empleado emp : empleados) {
            emp.mostrarDatos();
        }
    }
}
