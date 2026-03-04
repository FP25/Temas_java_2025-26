package comunicacionHilos;

public class Compartir {
    public static void main(String[] args) {
        Contador cont=new Contador(100);
        HiloSumador hS=new HiloSumador("sumador",cont);
        HiloRestador hR=new HiloRestador("restador",cont);

        hS.start();
        hR.start();

    }
}
