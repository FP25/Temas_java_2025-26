package Punto_2;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Scanner;

public class escriba {

    public static void main(String[] args) {
        Scanner sn=new Scanner(System.in);

        System.out.println("Introduzca  un mensaje");
        String mensaje=sn.nextLine()+"\n";

        ProcessBuilder builder=new ProcessBuilder("java","Punto_2.copista");
        File dic=new File("C:\\Users\\Usuario\\IdeaProjects\\Examen_Primera_PSP_Feliipe_Parra\\out\\production\\Examen_Primera_PSP_Feliipe_Parra");
        Process proceso=null;
        builder.directory(dic);

        try{
            proceso=builder.start();

            OutputStream os=proceso.getOutputStream();
            os.write(mensaje.getBytes()); // esto se guardara en el txt del out
            os.flush();
            os.close();

            System.out.println("Operacion realizada");

        }catch (IOException e){
            System.out.println(e);
        }



    }
}
