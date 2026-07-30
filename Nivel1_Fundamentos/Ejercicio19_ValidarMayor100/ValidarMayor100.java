import java.util.Scanner;

public class ValidarMayor100 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número mayor a 100: ");
        
        try {
            int numero = scanner.nextInt();
            validarNumero(numero);
            System.out.println("Número aceptado: " + numero);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error de entrada.");
        } finally {
            scanner.close();
        }
    }
    
    public static void validarNumero(int num) {
        if (num <= 100) {
            throw new IllegalArgumentException("El número no es mayor a 100.");
        }
    }
}
