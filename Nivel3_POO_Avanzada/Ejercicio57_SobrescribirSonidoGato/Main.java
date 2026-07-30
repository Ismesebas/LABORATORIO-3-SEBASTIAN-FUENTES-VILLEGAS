public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 57: Sobrescribir Sonido Gato ---");
        Animal miGato = new Gato("Pelusa", 4);
        miGato.mostrarInfo();
        miGato.sonido(); // Debe decir Miau miau
    }
}
