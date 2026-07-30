public class Carro implements Vehiculo {
    private String marca;
    private int velocidad;

    public Carro(String marca) {
        this.marca = marca;
        this.velocidad = 0;
    }

    @Override
    public void acelerar() {
        velocidad += 10;
        System.out.println("El carro " + marca + " ha acelerado. Velocidad actual: " + velocidad + " km/h.");
    }

    @Override
    public void frenar() {
        if (velocidad >= 10) velocidad -= 10;
        else velocidad = 0;
        System.out.println("El carro " + marca + " ha frenado. Velocidad actual: " + velocidad + " km/h.");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Carro Marca: " + marca + ", Velocidad: " + velocidad + " km/h.");
    }
}
