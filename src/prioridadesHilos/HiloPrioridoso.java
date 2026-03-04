package prioridadesHilos;

public class HiloPrioridoso extends Thread {

    public HiloPrioridoso(String name){
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(getName()+": "+i);
            try{
                sleep(1000);
            }catch (InterruptedException e){
                e.fillInStackTrace();
            }

        }
    }


    public static void main(String[] args) {
        HiloPrioridoso h1 = new HiloPrioridoso("Laura");
        HiloPrioridoso h2 = new HiloPrioridoso("Ñeño");

        h1.start();
        h1.setPriority(1);

        h2.setPriority(10);

        h2.start();
    }
}