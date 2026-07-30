import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 70: Implementar Moto y Lista de Vehículos ---");
        
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();
        vehiculos.add(new Carro("Honda"));
        vehiculos.add(new Moto("Yamaha"));
        vehiculos.add(new Carro("Ford"));
        
        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            v.acelerar();
            v.frenar();
            System.out.println("------------");
        }
    }
}
