package hilos;

public class HiloThread extends Thread{
    public HiloThread(String nombre){
        super(nombre);
    }

    @Override
    public void run() {
        System.out.println("Creacion de: "+ this);
        System.out.println(this.getName());
    }

    public static void main(String[] args) {
        System.out.println("INICIO");
        new HiloThread("hito").start();
        System.out.println("FINAL");

    }

}