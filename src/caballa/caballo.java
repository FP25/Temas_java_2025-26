package caballa;

import java.util.Comparator;
import java.util.random.RandomGenerator;

public class caballo extends Thread{

    String movimiento="";
    float tiempoAcabado=0;

    public caballo(String nombre){
        super(nombre);
    }

    @Override
    public void run() {
        System.out.println(this.getName()+" comienzo la carrera..");
        carrera(6);

    }

    public void carrera(int longCarre){
        int cantMovI= RandomGenerator.getDefault().nextInt(0,3);
        int cantMov=0;
        System.out.println(muevete(cantMovI)+this.getName().charAt(0));
        boolean acabo=false;
        while (!acabo){
            if (movimiento.length()<=8){
                cantMov= RandomGenerator.getDefault().nextInt(0,2);
                muevete(cantMov);
            }
            System.out.println(movimiento+this.getName().charAt(0));
            System.out.println();
            if(movimiento.length()>=longCarre){
                acabo=true;
                System.out.println("El caballo: "+this.getName()+" ha finalizado la carrera.");
                tiempoAcabado=System.nanoTime();
            }
        }
    }

    public String muevete(int cant){
        movimiento+="-".repeat(cant);

        return movimiento;
    }

    public float getTiempo(){
        return tiempoAcabado;
    }
}
