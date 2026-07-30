import java.util.Scanner;

public class MensajePersonalizado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Mensaje Personalizado en Excepción ---");
        System.out.print("Ingrese un texto para convertir a número: ");
        String texto = scanner.nextLine();

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número válido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error personalizado: Lo que escribiste ('" + texto + "') no es un número entero válido.");
        }
        
        scanner.close();
    }
}
