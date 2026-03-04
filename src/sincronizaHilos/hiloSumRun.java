package sincronizaHilos;

import comunicacionHilos.Contador;

public class hiloSumRun implements Runnable{

    private int contAdd;
    private Contador cont;
    private Thread hilo;

    public hiloSumRun(String name,int contSum,Contador cont){
        hilo=new Thread(this,name);
        this.contAdd=contSum;
        this.cont=cont;
    }

    @Override
    public void run() {
        synchronized (cont){
            for (int i = 0; i <contAdd; i++) {
                cont.crece();
            }
            System.out.println(hilo.getName()+" Sumo "+contAdd+" y termino siendo "+cont.getCont());
        }
    }
    public void provamelo(){
        hilo.start();
    }
}