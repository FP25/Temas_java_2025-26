package EjCuendaBancaria;

public class Cajero {
    public static void main(String[] args) {
        Cuenta cuenta=new Cuenta(1000);
        SacarDinero tran1=new SacarDinero("jorge",cuenta,700);
        SacarDinero tran2=new SacarDinero("yasbleidy",cuenta,500);

        tran1.start();
        tran2.start();
    }

}
