package comenzandoProcesos;

import java.io.*;
import java.util.Scanner;

public class ejercicio4_2 {
    public static void main(String[] args) {
        Scanner sn=new Scanner(System.in);
        System.out.println("Ingrese una cadena");
        String cadena= sn.nextLine();

        ProcessBuilder builder=new ProcessBuilder("java","comenzandoProcesos.ejercicio4",cadena);
        File archivo=new File("C:\\Users\\Usuario\\IdeaProjects\\cosa\\out\\production\\cosa");
        Process proceso=null;
        builder.directory(archivo);

        try{
            proceso=builder.start();
            BufferedReader lector=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea= lector.readLine();
            if (linea==null){
                System.out.println("pa no na aqui");
            }else{
                BufferedWriter escritor=new BufferedWriter(new FileWriter("ejercicio4.txt"));
                while (linea!=null){
                    escritor.write(linea);
                    escritor.newLine();
                    linea=lector.readLine();

                }
                escritor.close();
                System.out.println("~~~~~~~~~~~Texto guardado correctamente~~~~~~~~~~~~~");

            }

        }catch (IOException e){
            e.printStackTrace();
        }


    }
}
