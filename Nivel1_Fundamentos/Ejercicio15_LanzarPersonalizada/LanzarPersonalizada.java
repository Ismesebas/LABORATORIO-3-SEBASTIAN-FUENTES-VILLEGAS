import java.util.Scanner;

public class LanzarPersonalizada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        
        try {
            int edad = scanner.nextInt();
            validarEdad(edad);
            System.out.println("Edad válida. Acceso permitido.");
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error de entrada.");
        } finally {
            scanner.close();
        }
    }
    
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 18) {
            throw new EdadInvalidaException("Debe ser mayor de 18 años.");
        }
    }
}
