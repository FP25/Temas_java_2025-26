package comunicacionHilos;

public class HiloSumador extends Thread {
    private Contador contador;

    public HiloSumador(String n, Contador c) {
        setName(n);
        this.contador = c;
    }

    public void run() {
        for (int i = 0; i < 300; i++) {
            contador.crece();


        }
        System.out.println(getName()+" el contador vale "+contador.getCont());
    }
}
