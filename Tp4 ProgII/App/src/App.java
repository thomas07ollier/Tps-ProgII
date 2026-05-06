import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class App {


        public static void main(String[] args) {

            //seccion 1
        
            String texto = "abc";

                try {
                    int resultado = Integer.parseInt(texto);
                    System.out.println("El resultado es: " + resultado);
                } catch (NumberFormatException e) {
                    System.out.println("Error: El texto " + texto + " no se puede convertir a numero");
                    System.out.println("Mensaje de error: " + e.getMessage());
                    System.out.println("Tipo de excepción: " + e.getClass().getName());
                }
            
            dividir();

            String ejemplo = "Hola";

                try { 
                    int ejemploInt = Integer.parseInt(ejemplo);
                    int Div = ejemploInt / 10;
                    System.out.println("El resultado es: " + Div);
                } catch (NumberFormatException  | ArithmeticException e) {
                    System.out.println("Error de calculo o conversion");
                }

                   
        //seccion 3
        CuentaBancaria cuenta = new CuentaBancaria(1000);

            try {
                cuenta.retirar(1500); // Provoca la excepción
            } catch (SaldoInsuficienteException e) {
                System.out.println("Error: " + e.getMessage());
            }


        try {
            Producto p = new Producto("Celular", -100);
        } catch (ProductoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //seccion 4

            try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {

            String linea;

                while ((linea = br.readLine()) != null) {
                    System.out.println(linea);
                }

            } catch (IOException e) {
                System.out.println("Error al leer el archivo: " + e.getMessage());
            }
        

            
        //seccion 2
    
            registrarUsuario("Juan", 25);     
            registrarUsuario("", 20);         
            registrarUsuario("Ana", -5);     


        }




        //seccion 1
        
        public static void dividir(){
            try{
                int resultado = 10/0;
                System.out.println("El resultado es: " + resultado);
            } catch (ArithmeticException e){ 
                System.out.println("Error:" + e.getMessage());
            } finally {
                System.out.println("Limpieza final");
            }
        
        }


        //seccion 2
        public static void registrarUsuario(String nombre, int Edad){
            if (nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio");
            }
            if (Edad < 0){
            throw new IllegalArgumentException("La edad no puede ser negativa");
            }       
            System.out.println("Usuario registrado: " + nombre + ", Edad: " + Edad);                     
        }

}
