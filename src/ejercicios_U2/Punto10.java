package ejercicios_U2;

public class Punto10 implements Runnable{

    private int strt;
    private int fin;
    private String name;

    public Punto10(String name,int comienzo,int fin_hasta){
        this.name=name;
        this.strt=comienzo;
        this.fin=fin_hasta;
    }

    @Override
    public void run() {
        for(int i=strt;i<fin;i++) {
            System.out.println(name+" esta en el bucle");
        }
        System.out.println(name+" salio Dl bucle");
    }



    public static void main(String[] args) {
        Thread h1=new Thread(new Punto10("habraham",0,6));
        Thread h2=new Thread(new Punto10("damian",8,12));
        Thread h3=new Thread(new Punto10("yasbleidy",6,9));
        Thread h4=new Thread(new Punto10("yarixa",4,21));
        Thread h5=new Thread(new Punto10("yusbleydi",3,18));

        h1.start();
        try{
            h1.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        h2.start();
        try{
            h2.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        h3.start();
        try{
            h3.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        h4.start();
        try{
            h4.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        h5.start();
        try{
            h5.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }

    }

}
