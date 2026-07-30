import java.util.Scanner;

public class ValidarLongitudTexto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una descripción (máximo 20 caracteres): ");
        String texto = scanner.nextLine();
        
        try {
            validarLongitud(texto, 20);
            System.out.println("Descripción guardada con éxito.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    
    public static void validarLongitud(String texto, int maxLength) {
        if (texto != null && texto.length() > maxLength) {
            throw new IllegalArgumentException("El texto excede la longitud máxima permitida de " + maxLength + " caracteres.");
        }
    }
}
