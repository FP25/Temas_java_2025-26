package Runnables;

public class Ejemplo_Runnable implements Runnable{

    private int iteraciones;
    private Thread hilo;

    public Ejemplo_Runnable(String nombre,int iteraciones){
        hilo=new Thread(this,nombre);
        this.iteraciones=iteraciones;
    }

    @Override
    public void run() {

        System.out.println(hilo.getName()+" ha comenzado la carrera.");
        for (int i = 0; i < iteraciones; i++) {
            System.out.println(hilo.getName()+" : "+i);
        }
        System.out.println("\n"+hilo.getName()+" ha acabado la carrera.");
    }

    public void jugar(){
        hilo.start();
    }
    public void prioridad(){
        try{
            hilo.join();
        }catch (InterruptedException e){
            e.fillInStackTrace();
        }
    }

    public static void main(String[] args) {

        Ejemplo_Runnable jugador_1 =new Ejemplo_Runnable("jose",4);
        Ejemplo_Runnable jugador_2 =new Ejemplo_Runnable("federico",6);
        Ejemplo_Runnable jugador_3 =new Ejemplo_Runnable("maria",5);

        jugador_1.jugar();

        jugador_1.prioridad();
        jugador_2.jugar();
        jugador_3.jugar();

    }
}
