import java.util.Scanner;

public class ValidarPositivo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Validar Número Positivo ---");
        System.out.print("Ingrese un número positivo: ");
        
        try {
            int numero = scanner.nextInt();
            if (numero < 0) {
                throw new Exception("El número ingresado es negativo.");
            }
            System.out.println("Número ingresado correctamente: " + numero);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        scanner.close();
    }
}
