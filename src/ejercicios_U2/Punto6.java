package ejercicios_U2;

public class Punto6 extends Thread{

    private int strt;
    private int fin;

    public Punto6(String name,int comienzo,int fin_hasta){
        setName(name);
        this.strt=comienzo;
        this.fin=fin_hasta;
    }

    @Override
    public void run() {
        for(int i=strt;i<fin;i++) {
            System.out.println(getName()+" esta en el bucle");
        }
        System.out.println(getName()+" salio Dl bucle");
    }

    public void rotenEnOrden(){
        try {
            join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }



    public static void main(String[] args) {
        Punto6 h1=new Punto6("habraham",0,6);
        Punto6 h2=new Punto6("damian",8,12);
        Punto6 h3=new Punto6("yasbleidy",6,9);
        Punto6 h4=new Punto6("yarixa",4,21);
        Punto6 h5=new Punto6("yusbleydi",3,18);

        // Punto 6 (sin join)
        h1.start();
        h2.start();
        h3.start();
        h4.start();
        h5.start();

        /* // Este bloque es el punto 7 (con join)
        h1.start();
        h1.rotenEnOrden();
        h2.start();
        h2.rotenEnOrden();
        h3.start();
        h3.rotenEnOrden();
        h4.start();
        h4.rotenEnOrden();
        h5.start();
         */

    }
}
