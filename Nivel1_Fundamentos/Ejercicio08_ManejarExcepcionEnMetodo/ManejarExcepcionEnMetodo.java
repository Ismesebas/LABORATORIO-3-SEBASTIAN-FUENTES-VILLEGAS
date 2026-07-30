import java.util.Scanner;

public class ManejarExcepcionEnMetodo {
    
    public static void procesarNumero() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número para procesar (fallará si no es entero): ");
        
        try {
            int numero = Integer.parseInt(scanner.nextLine());
            System.out.println("Número procesado exitosamente: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error manejado dentro del método: El formato es incorrecto.");
        } finally {
            scanner.close();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("--- Manejar Excepción en Método ---");
        procesarNumero();
        System.out.println("El programa principal continúa después de llamar al método.");
    }
}
