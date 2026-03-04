package EjCuendaBancaria;

public class Cuenta {

    private int saldo;
    public Cuenta(int saldo){
        this.saldo=saldo;
    }


    public int consultaSaldo(){
        return saldo;
    }

    public void restarsaldo(int cantidad){saldo-=cantidad;}

    public synchronized void retirarDinero(int cantidad,String dueño){
        if (saldo>=cantidad){
            System.out.println(dueño+" ha retirado "+cantidad+" de dinero.");
            restarsaldo(cantidad);
            System.out.println(dueño+"(Tu cuenta ahora tiene "+consultaSaldo()+")");
        }
        else {
            System.out.println(dueño+", tu cuenta tiene "+consultaSaldo()+"€, y la cantidad sobrepasa lo que tienes operacion cancelada.");
        }

        if (consultaSaldo()<0){
            System.out.println(dueño+"Pa primero hay que pagar para poder retirar: "+consultaSaldo());
        }

    }
}
