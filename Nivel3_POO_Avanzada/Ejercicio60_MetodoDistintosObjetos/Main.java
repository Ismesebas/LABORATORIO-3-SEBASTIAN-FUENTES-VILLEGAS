public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 60: Método en Distintos Objetos ---");
        Animal p = new Perro("Toby", 2, "Pug");
        Animal g = new Gato("Tom", 3);
        
        System.out.println("Ejecutando sonido en distintos objetos:");
        hacerSonidoAnimal(p);
        hacerSonidoAnimal(g);
    }
    
    public static void hacerSonidoAnimal(Animal a) {
        System.out.print("El animal " + a.nombre + " dice: ");
        a.sonido();
    }
}
