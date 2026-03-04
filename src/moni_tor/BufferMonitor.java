package moni_tor;

public class BufferMonitor {

    private int almacenamiento;
    private boolean estalleno=false;

    public synchronized void producir(int cantidad) throws InterruptedException {

        while (estalleno){
            wait();
        }
        almacenamiento+=cantidad;
        System.out.println("Se ha producido: "+cantidad);
        notifyAll();
        estalleno=true;
    }

    public synchronized int consumir() throws InterruptedException {
        while (!estalleno){
            wait();
        }
        int valor=almacenamiento;
        System.out.println("Se ha consumido: "+almacenamiento);
        notifyAll();
        estalleno=true;
        return valor;
    }
}
