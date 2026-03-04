package caballa;

import java.util.ArrayList;
import java.util.Scanner;

public class punto_3 {

    public static void main(String[] args) {

        Scanner sn = new Scanner(System.in);

        ArrayList<caballo> caballos = new ArrayList<caballo>();
        ArrayList<caballo> llegadas = new ArrayList<caballo>(caballos);
        caballo c1 = new caballo("silvia");
        caballo c2 = new caballo("gold_ship");
        caballo c3 = new caballo("chichi");
        caballos.add(c1);
        caballos.add(c2);
        caballos.add(c3);


        System.out.println("Bienvenido a este juego de apuesta de caballos tenemos los siguientes caballos:");
        for(caballo c:caballos){
            System.out.println("- "+c.getName());
        }
        System.out.println("\n Por cual te gustaria apostar?");
        String apuesta=sn.nextLine();
        for (int i = 0; i <caballos.size(); i++) {// mejora por si escribe un caballo que no esta.

            if(apuesta.equals(caballos.get(i).getName())){
                System.out.println("Breve ...\n Cuanto quieres apostar por el caballo");
            }
        }

        float cantidadApuesta=sn.nextFloat();
        System.out.println("Tu caballo es: "+apuesta+" y has apostado: "+cantidadApuesta+"€");
        System.out.println("Mira la carrera y buena suerte.");


        System.out.println("caballos preparandose..");
        for(caballo c:caballos){
            try{
                c.join();
            }catch (InterruptedException e){
                System.out.println(e);
            }
            c.start();
        }




    }
}
