public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 69: Implementar Carro ---");
        Vehiculo miCarro = new Carro("Toyota");
        miCarro.mostrarInfo();
        miCarro.acelerar();
        miCarro.acelerar();
        miCarro.frenar();
        miCarro.mostrarInfo();
    }
}
