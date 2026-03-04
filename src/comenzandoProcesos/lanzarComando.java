package comenzandoProcesos;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class lanzarComando {

    public static void main(String[] args) {

        ProcessBuilder builder=new ProcessBuilder("java","comenzandoProcesos.procesos");
        Process proceso=null;
        File directorio=new File(".\\out/production/cosa");
        builder.directory(directorio);
        int rd;


        try {

            proceso = builder.start();
            InputStream flujo=proceso.getInputStream();

            while ((rd=flujo.read())!=-1){
                System.out.print((char) rd);
            }

            flujo.close();


        }catch (IOException e){
            e.printStackTrace();
        }

        System.out.println("\n Este es otro programa.");

    }

}
