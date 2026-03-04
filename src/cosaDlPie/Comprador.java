package cosaDlPie;

public class Comprador extends Thread{

    String nombre;
    Vitrina vitrina;
    int cantidadComprada;

    public Comprador(Vitrina vitrina,String nombre,int cantCompraa) {
        setName(nombre);
        this.nombre = nombre;
        this.vitrina = vitrina;
        this.cantidadComprada=cantCompraa;
    }

    @Override
    public void run() {
        for (int i = 0; i <cantidadComprada; i++) {
            vitrina.comprar(nombre);
        }
    }
}
