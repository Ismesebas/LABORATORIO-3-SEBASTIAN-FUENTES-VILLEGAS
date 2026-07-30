import java.util.Scanner;

public class ValidarEdad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Validar Edad ---");
        System.out.print("Ingrese su edad: ");
        
        try {
            int edad = scanner.nextInt();
            if (edad < 0) {
                throw new IllegalArgumentException("La edad no puede ser negativa.");
            }
            System.out.println("Edad registrada correctamente: " + edad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: Ingrese un valor numérico.");
        }
        
        scanner.close();
    }
}
