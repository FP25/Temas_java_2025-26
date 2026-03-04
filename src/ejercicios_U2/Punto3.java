package ejercicios_U2;

public class Punto3 implements Runnable {

    private Thread hilo;

    public Punto3(String mensaje) {
        this.hilo = new Thread(this);
        hilo.setName(mensaje);
        hilo.start();
    }

    @Override
    public void run() {
        System.out.println("Hola mundo, junto con un mensaje| " + hilo.getName() + " ID_creo: " + hilo.getId());
    }


    public static void main(String[] args) {
        new Punto3("kikioro");
        new Punto3("siproco");
        new Punto3("azufre");
        new Punto3("ulquiora");
        new Punto3("euclides");
        new Punto3("diogenes");
        new Punto3("kaprekal");
        new Punto3("Etman");

    }
}
