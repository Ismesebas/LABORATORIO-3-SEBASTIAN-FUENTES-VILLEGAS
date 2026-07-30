import java.util.Scanner;

public class ConvertirTextoANumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Convertir Texto a Número ---");
        System.out.print("Ingrese un número como texto (ej. 123): ");
        String texto = scanner.nextLine();

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("El número convertido es: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: El texto introducido no tiene formato de número.");
        }
        
        scanner.close();
    }
}
