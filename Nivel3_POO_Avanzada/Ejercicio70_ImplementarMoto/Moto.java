public class Moto implements Vehiculo {
    private String modelo;
    private int velocidad;

    public Moto(String modelo) {
        this.modelo = modelo;
        this.velocidad = 0;
    }

    @Override
    public void acelerar() {
        velocidad += 15;
        System.out.println("La moto " + modelo + " ha acelerado rápido. Velocidad actual: " + velocidad + " km/h.");
    }

    @Override
    public void frenar() {
        if (velocidad >= 15) velocidad -= 15;
        else velocidad = 0;
        System.out.println("La moto " + modelo + " ha frenado. Velocidad actual: " + velocidad + " km/h.");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Moto Modelo: " + modelo + ", Velocidad: " + velocidad + " km/h.");
    }
}
