public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 54: Sobrescribir Método ---");
        Animal miPerro = new Perro("Rex", 4, "Pastor Alemán");
        miPerro.mostrarInfo();
        miPerro.sonido(); // Comportamiento polimórfico
    }
}
