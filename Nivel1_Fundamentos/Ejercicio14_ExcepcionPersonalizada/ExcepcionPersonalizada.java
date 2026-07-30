public class ExcepcionPersonalizada {
    public static void main(String[] args) {
        try {
            lanzarError();
        } catch (MiExcepcion e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
    
    public static void lanzarError() throws MiExcepcion {
        throw new MiExcepcion("Este es un error personalizado.");
    }
}
