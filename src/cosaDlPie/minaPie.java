package cosaDlPie;

public class minaPie {
    public static void main(String[] args) {

        Vitrina vitrina=new Vitrina();
        Repostero r1=new Repostero(vitrina,"Angelo","Natà",5);
        Repostero r2=new Repostero(vitrina,"Gabriel","Chocolate",2);
        Repostero r3=new Repostero(vitrina,"Patricio","Fresa",1);

        Comprador c1=new Comprador(vitrina,"fabio",6);
        Comprador c2=new Comprador(vitrina,"alba",6);

        r1.start();
        r2.start();
        r3.start();
        c1.start();
        c2.start();

    }
}

