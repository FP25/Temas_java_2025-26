package moni_tor;

public class menu {
    public static void main(String[] args) {
        BufferMonitor monitor=new BufferMonitor();
        Thread productor=new Thread(new Productor(monitor));
        Thread consumidor=new Thread(new Consumidor(monitor));

        productor.start();
        consumidor.start();

    }
}
