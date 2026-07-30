public class ErrorControlado {
    public static void main(String[] args) {
        System.out.println("Iniciando programa...");
        try {
            simularError();
        } catch (Exception e) {
            System.out.println("Se capturó un error controlado: " + e.getMessage());
        }
        System.out.println("Programa finalizado correctamente.");
    }
    
    public static void simularError() throws Exception {
        System.out.println("Ejecutando proceso...");
        throw new Exception("Fallo simulado en el proceso.");
    }
}
