package cosaDlPie;

public class Repostero extends Thread{

    private Vitrina vitrina;
    private String nombre;
    private String sabor;
    private int cantidadProducida;

    public Repostero(Vitrina vitrina,String nombre,String sabor,int cantidad){
        setName(nombre);
        this.vitrina=vitrina;
        this.nombre=nombre;
        this.sabor=sabor;
        this.cantidadProducida =cantidad;
    }

    @Override
    public void run() {
        for (int i = 0; i < cantidadProducida; i++) {
            vitrina.hornear(nombre,sabor);
        }
    }
}
