import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 65: Clase Círculo ---");
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el radio del círculo: ");
        double radio = sc.nextDouble();
        
        Circulo c = new Circulo(radio);
        System.out.println("El área del círculo es: " + c.area());
        sc.close();
    }
}
