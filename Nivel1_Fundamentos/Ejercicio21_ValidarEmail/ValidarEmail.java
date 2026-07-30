import java.util.Scanner;

public class ValidarEmail {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su dirección de correo electrónico: ");
        String email = scanner.nextLine();
        
        try {
            validar(email);
            System.out.println("Correo válido.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    
    public static void validar(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("El correo debe contener '@' y un punto.");
        }
    }
}
