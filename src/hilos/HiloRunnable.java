package hilos;

public class HiloRunnable implements Runnable{

    Thread hilo;

    public HiloRunnable(String nombre){
        hilo=new Thread(this,nombre);
        System.out.println("Creado el "+hilo.getName());
        hilo.start();
    }


    @Override
    public void run() {
        System.out.println("Ejecutando el hilo "+hilo.getName());
    }

    public static void main(String[] args) {
        System.out.println("Creando un hilo en main:");
        new HiloRunnable("mi primer hilo");
        new HiloRunnable("Mi segundo hilo");
        System.out.println("Fin del hilo.");
    }

}
