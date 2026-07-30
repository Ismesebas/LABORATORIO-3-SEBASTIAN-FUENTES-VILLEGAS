public class Main {
    public static void main(String[] args) {
        Empleado emp = new Empleado();
        emp.setNombre("Marta");
        emp.setSalario(2500);
        System.out.println("Nombre: " + emp.getNombre() + ", Salario: " + emp.getSalario());
    }
}
