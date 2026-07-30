import java.util.Scanner;

public class ValidarContrasena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Validar Contraseña ---");
        System.out.print("Ingrese una nueva contraseña (mínimo 8 caracteres): ");
        
        try {
            String contrasena = scanner.nextLine();
            if (contrasena.length() < 8) {
                throw new Exception("La contraseña es demasiado corta.");
            }
            System.out.println("Contraseña configurada con éxito.");
        } catch (Exception e) {
            System.out.println("Error de seguridad: " + e.getMessage());
        }
        
        scanner.close();
    }
}
