import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 64: Implementación Completa de Área Cuadrado ---");
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el lado del cuadrado: ");
        double lado = sc.nextDouble();
        
        Cuadrado c = new Cuadrado(lado);
        System.out.println("El área del cuadrado de lado " + c.getLado() + " es: " + c.area());
        sc.close();
    }
}
