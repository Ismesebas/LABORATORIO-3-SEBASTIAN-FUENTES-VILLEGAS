import java.util.InputMismatchException;
import java.util.Scanner;

public class MultiplesExcepciones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] divisores = {2, 0, 4}; // El 0 provocará ArithmeticException
        
        System.out.println("--- Múltiples Excepciones ---");
        System.out.print("Ingrese un número para dividir: ");
        
        try {
            int numero = scanner.nextInt();
            System.out.print("Ingrese el índice del divisor (0 a 2): ");
            int indice = scanner.nextInt();
            
            int resultado = numero / divisores[indice];
            System.out.println("El resultado de la división es: " + resultado);
        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar números enteros.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: El índice del divisor está fuera de rango.");
        } catch (ArithmeticException e) {
            System.out.println("Error: División entre cero no permitida.");
        }
        
        scanner.close();
    }
}
