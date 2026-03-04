package comenzandoProcesos;

import java.io.IOException;
import java.io.InputStream;

public class procesos {
    public static void main(String[] args) throws IOException {

        /* ProcessBuilder abreNotepad=new ProcessBuilder("notepad");
        abreNotepad.start();*/

        ProcessBuilder constructorProceso=new ProcessBuilder("cmd","/C","dir");
        Process proceso=null;
        int c;

        try{
            proceso=constructorProceso.start();

            InputStream flujo=proceso.getInputStream();

            while ((c=flujo.read())!=-1){
                System.out.print((char) c);
            }

            flujo.close();



            int codigoSalida=proceso.waitFor();

            System.out.println("El codigo de salida es: "+codigoSalida);



        }catch (IOException | InterruptedException e){
            System.out.println(e);
        }






    }
}