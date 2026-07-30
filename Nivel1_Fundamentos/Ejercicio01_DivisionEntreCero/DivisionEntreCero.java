import java.util.Scanner;

public class DivisionEntreCero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- División entre cero ---");
        System.out.print("Ingrese el numerador: ");
        int numerador = scanner.nextInt();
        System.out.print("Ingrese el denominador: ");
        int denominador = scanner.nextInt();

        try {
            int resultado = numerador / denominador;
            System.out.println("El resultado de la división es: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No es posible dividir entre cero.");
        }
        
        scanner.close();
    }
}
