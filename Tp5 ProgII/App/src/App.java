public class App {
    public static void main(String[] args) throws InterruptedException {
            
        // seccion 1.1
        TareaHilo h1 = new TareaHilo();
        TareaHilo h2 = new TareaHilo();

        h1.setName("Hilo 1");
        h2.setName("Hilo 2");

        h1.start();
        h2.start();

            System.out.println("seccion 1.2");
        // seccion1.2
        Contador contador = new Contador();
        TareaRunnable tarea = new TareaRunnable(contador);

        Thread r1 = new Thread(tarea);
        Thread r2 = new Thread(tarea);

        r1.setName("Hilo A");
        r2.setName("Hilo B");

        r1.start();
        r2.start();

            System.out.println("seccion 2");

        // seccion 2
        Contador contador2 = new Contador();

        HiloContador c1 = new HiloContador(contador2);
        HiloContador c2 = new HiloContador(contador2);

        c1.start();
        c2.start();

        try {
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Valor final del contador: " + contador.getValor());

            System.out.println("seccion 4.1");
        //seccion 4.1
            Contador contador3 = new Contador();
            Thread hilo1 = new Thread(new TareaRunnable(contador3));
            Thread hilo2 = new Thread(new TareaRunnable(contador3));

            hilo1.setName("Hilo Baja Prioridad");
            hilo2.setName("Hilo Alta Prioridad");

            // Prioridades
            hilo1.setPriority(1);   // mínima
            hilo2.setPriority(10);  // máxima

            hilo1.start();
            hilo2.start();

            hilo1.join();
            hilo2.join();

            System.out.println("Valor final: " + contador3.getValor());

            //seccion 4.2
            System.out.println("seccion 4.2");
            Thread hilo = new Thread(new TareaLarga());

            hilo.start();

            System.out.println("Esperando que termine el hilo...");
            hilo.join(); 

            System.out.println("El hilo terminó, sigo con el main");


             Thread hiloo = new Thread(new TareaLarga());

                hiloo.start();

                Thread.sleep(3000); // dejo que trabaje un poco

                System.out.println("Interrumpiendo el hilo...");
                hilo.interrupt(); // 🔴 intenta detenerlo

                System.out.println("El main sigue ejecutándose");
        }
        
}
    

