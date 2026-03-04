package EjCuendaBancaria;

public class SacarDinero extends Thread{

    private Cuenta cuenta;
    private int count;

    public SacarDinero(String name,Cuenta cuenta,int cantidad) {
        setName(name);
        this.cuenta = cuenta;
        this.count=cantidad;
    }

    @Override
    public void run() {
        cuenta.retirarDinero(count,getName());

    }
}
