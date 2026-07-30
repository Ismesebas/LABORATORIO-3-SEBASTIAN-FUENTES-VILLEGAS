import java.util.Scanner;

public class IndiceArreglo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = {10, 20, 30, 40, 50};
        
        System.out.println("--- Índice de Arreglo ---");
        System.out.print("Ingrese el índice del arreglo que desea consultar (0 a 4): ");
        
        try {
            int indice = scanner.nextInt();
            int valor = numeros[indice];
            System.out.println("El valor en el índice " + indice + " es: " + valor);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: El índice ingresado está fuera de los límites del arreglo.");
        } catch (Exception e) {
            System.out.println("Error: Entrada no válida.");
        }
        
        scanner.close();
    }
}
