package comenzandoProcesos;

import java.io.*;
import java.util.Scanner;

public class ejercicio3 {

    public static void main(String[] args) {
        Scanner sn=new Scanner(System.in);

        System.out.println("escribe una cadena.");
        String cadena=sn.nextLine();

        ProcessBuilder builder=new ProcessBuilder("java","comenzandoProcesos.ejercicio2",cadena);
        Process proceso=null;
        File directorio=new File("C:\\Users\\Usuario\\IdeaProjects\\cosa\\out\\production\\cosa");
        builder.directory(directorio);

        try{
            proceso=builder.start();
            BufferedReader lector=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea=lector.readLine();
            if (linea==null){
                System.out.println("No hay lineas.");
            }else {
                BufferedWriter escritor=new BufferedWriter(new FileWriter("ejercicio3.txt"));
                while (linea!=null){
                    escritor.write(linea);
                    escritor.newLine();
                    linea=lector.readLine();
                }
                escritor.close();
                System.out.println("~~~~~~~~~~~~~Tu archivo se ha guardado correctamente~~~~~~~~~~~");
            }
        }
        catch (IOException e){
            System.out.println(e);
        }
    }

}
