package sincronizaHilos;

import comunicacionHilos.Contador;

public class hiloSum extends Thread{

    private Contador contador;
    private int countAdd;

    public hiloSum(String name,int cantSum,Contador cont){
        setName(name);
        this.contador=cont;
        this.countAdd=cantSum;
    }

    public void run() {
        //synchronized (contador){
            for (int i = 0; i < countAdd; i++) {
                contador.crece();
            }
            System.out.println(getName()+" Sumo "+countAdd+" y termino siendo "+contador.getCont());
        //}
    }
}
