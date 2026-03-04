package comenzandoProcesos;

import java.io.File;
import java.io.InputStream;
import java.util.Scanner;

public class ejercicio2Extra {
    public static void main(String[] args) {
        Scanner sn=new Scanner(System.in);

        System.out.println("Introduzca una cadena de texto.");
        String candena=sn.nextLine();

        ProcessBuilder builder=new ProcessBuilder("java","comenzandoProcesos.ejercicio2",candena);
        Process proceso=null;
        File directorio=new File("C:\\Users\\Usuario\\IdeaProjects\\cosa\\out\\production\\cosa");
        builder.directory(directorio);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        int rd;
        try {
            proceso = builder.start();
            InputStream flujo = proceso.getInputStream();

            while ((rd = flujo.read()) != -1) {
                System.out.print((char) rd);
            }
            flujo.close();
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
