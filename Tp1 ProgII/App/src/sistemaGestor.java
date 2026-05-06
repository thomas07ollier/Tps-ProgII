public class sistemaGestor {
 
    public static final int MAX_CONECCIONES = 10; 


    public static void mostrarMaxConecciones(){
     System.out.println("maximas conecciones: " + MAX_CONECCIONES);
}
    
public static void main(String[] args) {
        
        //variable local que almacena el nombre del sistema
        String nombreSistema = "Sistema de Gestion";

        //variable local que indica si el sistema esat activo
        boolean activo = true;

        /**
         * Bloque de coniguracoin inicial del sistema 
         * Aca se podrian cargar parametros, configuraciones
         * o inicializar recursos necesarios
         */
        System.out.println("iniciando configiracion...");
        System.out.println("Nombre" + nombreSistema);
        System.out.println("Estado" + (activo ? "Activo" : "Inactivo"));

        //Mensaje final indicando que el sistema inicio correctamente 
        System.out.println("Sistema iniciado correctamente.");
        
        sistemaGestor.mostrarMaxConecciones();
        System.out.println(sistemaGestor.MAX_CONECCIONES);
    }



}