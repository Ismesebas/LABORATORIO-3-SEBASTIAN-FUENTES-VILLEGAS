import java.util.InputMismatchException;
import java.util.Scanner;

public class ErrorEntradaUsuario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su año de nacimiento: ");
        
        try {
            int anio = scanner.nextInt();
            System.out.println("Año registrado: " + anio);
        } catch (InputMismatchException e) {
            System.out.println("Error: Ha ingresado un valor que no es un número válido.");
        } finally {
            scanner.close();
        }
    }
}
