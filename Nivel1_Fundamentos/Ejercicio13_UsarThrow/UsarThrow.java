import java.util.Scanner;

public class UsarThrow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Usar Throw Manualmente ---");
        System.out.print("Ingrese su saldo actual: ");
        
        try {
            double saldo = scanner.nextDouble();
            if (saldo < 0) {
                // Se lanza la excepción de forma manual
                throw new RuntimeException("El saldo de una cuenta no puede ser menor a cero.");
            }
            System.out.println("Su saldo es válido: $" + saldo);
        } catch (RuntimeException e) {
            System.out.println("Excepción lanzada manualmente capturada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error en la entrada de datos.");
        }
        
        scanner.close();
    }
}
