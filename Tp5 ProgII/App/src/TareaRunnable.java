public class TareaRunnable implements Runnable {

    private Contador contador;

    public TareaRunnable(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        String nombreHilo = Thread.currentThread().getName();

        for (int i = 0; i < 5; i++) {
            contador.incrementar();
            System.out.println(nombreHilo + " ejecutando iteración " + i);
        }
    }
}