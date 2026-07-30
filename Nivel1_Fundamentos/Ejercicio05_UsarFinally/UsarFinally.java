import java.util.Scanner;

public class UsarFinally {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Uso del bloque finally ---");
        System.out.print("Ingrese el dividendo: ");
        
        try {
            String input = scanner.nextLine();
            int dividendo = Integer.parseInt(input);
            int resultado = dividendo / 0; // Provocamos un error
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Se produjo un error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("Bloque finally: Este mensaje se muestra siempre, haya o no excepción.");
            scanner.close();
        }
    }
}
