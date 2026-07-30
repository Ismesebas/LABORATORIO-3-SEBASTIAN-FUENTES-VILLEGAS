public class Main {
    public static void main(String[] args) {
        Empleado emp = new Empleado();
        emp.setNombre("Jorge");
        try {
            emp.setSalario(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
    }
}
