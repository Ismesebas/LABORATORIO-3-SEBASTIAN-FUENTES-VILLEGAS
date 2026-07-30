import java.util.InputMismatchException;
import java.util.Scanner;

public class ReintentarLectura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exito = false;
        
        while (!exito) {
            System.out.print("Ingrese un número entero positivo: ");
            try {
                int numero = scanner.nextInt();
                if (numero < 0) {
                    System.out.println("El número debe ser positivo. Intente de nuevo.");
                } else {
                    System.out.println("Número ingresado correctamente: " + numero);
                    exito = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Debe ingresar un número entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        scanner.close();
    }
}
