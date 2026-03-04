package comunicacionHilos;

public class Contador {
    int cont=0;

    public Contador(int cont) {
        this.cont = cont;
    }

    public void crece(){
        cont++;
    }

    public void noCrece(){
        cont--;
    }

    public int getCont(){
        return cont;
    }
}
