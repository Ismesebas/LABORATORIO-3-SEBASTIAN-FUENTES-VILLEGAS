import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidarEntradaNumerica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Validar Entrada Numérica ---");
        System.out.print("Ingrese un número entero: ");

        try {
            int numero = scanner.nextInt();
            System.out.println("Ha ingresado el número: " + numero);
        } catch (InputMismatchException e) {
            System.out.println("Error: La entrada no es un número válido.");
        }
        
        scanner.close();
    }
}
