package comunicacionHilos;

public class HiloRestador extends Thread{
    private Contador contador;

    public HiloRestador(String n, Contador c) {
        setName(n);
        this.contador = c;
    }

    public void run() {
        for (int i = 0; i < 300; i++) {
            contador.noCrece();


        }
        System.out.println(getName()+" el contador vale "+contador.getCont());
    }
}
