import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuConErrores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Opción A");
            System.out.println("2. Opción B");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                int opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        System.out.println("Ha seleccionado la Opción A.");
                        break;
                    case 2:
                        System.out.println("Ha seleccionado la Opción B.");
                        break;
                    case 3:
                        System.out.println("Saliendo del programa...");
                        salir = true;
                        break;
                    default:
                        System.out.println("Error: Opción no válida. Ingrese 1, 2 o 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Debe ingresar un número.");
                scanner.next(); // Limpiar el buffer
            }
        }
        scanner.close();
    }
}
