import java.util.Scanner;

public class ErrorCharAt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = scanner.nextLine();
        
        System.out.print("Ingrese el índice a buscar: ");
        try {
            int indice = scanner.nextInt();
            char caracter = palabra.charAt(indice);
            System.out.println("Carácter en el índice " + indice + ": " + caracter);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: El índice está fuera de los límites de la palabra.");
        } catch (Exception e) {
            System.out.println("Error: Entrada inválida.");
        } finally {
            scanner.close();
        }
    }
}
