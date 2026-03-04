package ejercicios_U2;

public class Punto11 extends Thread{

    public Punto11(String name){
        setName(name);
    }

    @Override
    public void run() {
        carrera();
        System.out.println(getName()+" ha acabado la carrera.");
    }

    public String carrera(){
        String movimiento="";
        boolean acabo=false;
        int cont=0;
        while (!acabo){
            if (cont<100) {
                movimiento+="-";
            }
            else {
                acabo=true;
            }
            System.out.println(movimiento+getName());
            cont++;
        }
        return movimiento;
    }

    public static void main(String[] args) {
        Punto11 h1=new Punto11("conaje");
        Punto11 h2=new Punto11("tortuga");
        Punto11 h3=new Punto11("ciguena");


        h1.start();
        h2.start();
        h3.start();


    }

}
