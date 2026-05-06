public class Reporte {
    public void generarEncabezado(){
        System.out.println ("reporte del sistema ");
    }

    public String ObtenerCuerpo(String cuerpo){
        return "este es el contenido del reporte";
    }

    public void mostrarSecciones(String... secciones) {
        if (secciones.length == 0) {
            System.out.println("No hay secciones para mostrar.");
            return;
        }

        System.out.println("Secciones del reporte"); 

            for (String seccion : secciones) {
                System.out.println(seccion);
            }
        }
    }

    

    

