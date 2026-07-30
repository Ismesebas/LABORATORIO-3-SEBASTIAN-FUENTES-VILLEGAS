import java.util.Scanner;

public class MetodoLanzaExcepcion {
    
    public static void comprobarPositivo(int numero) throws Exception {
        if (numero < 0) {
            throw new Exception("El número no puede ser negativo.");
        }
        System.out.println("El número " + numero + " es válido.");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Método que Lanza Excepción ---");
        System.out.print("Ingrese un número: ");
        
        try {
            int numero = scanner.nextInt();
            comprobarPositivo(numero);
        } catch (Exception e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
        
        scanner.close();
    }
}
