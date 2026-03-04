package comenzandoProcesos;

import java.io.*;

public class ejercicio4_3 {
    public static void main(String[] args) {

        try{
            BufferedReader lector=new BufferedReader(new FileReader("C:\\Users\\Usuario\\IdeaProjects\\cosa\\ejercicio3.txt"));
            String lineatxt=lector.readLine();

            if(lineatxt==null){
                System.out.println("No hay nada.");
            }
            else {
                ProcessBuilder builder=new ProcessBuilder("java","comenzandoProcesos.ejercicio4",lineatxt);
                File archivo=new File("C:\\Users\\Usuario\\IdeaProjects\\cosa\\out\\production\\cosa");
                Process proceso=null;
                builder.directory(archivo);

                proceso=builder.start();
                BufferedReader lector2=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
                String linea=lector2.readLine();
                if (linea==null){
                    System.out.println("Aqui no pasa.");
                }else{
                    BufferedWriter escritor=new BufferedWriter(new FileWriter("ejercicio4.txt"));
                    while (linea!=null){
                        escritor.write(linea);
                        escritor.newLine();
                        linea=lector.readLine();
                    }
                    escritor.close();
                    lector2.close();
                    lector.close();

                    System.out.println("~~~~~~~~~~~~~~~~Guardando cambios~~~~~~~~~~~~~~");
                }
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
