package Punto_2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class copista {
    public static void main(String[] args) {

        Scanner sn=new Scanner(System.in);
        String mensaje=sn.nextLine();

        try{

            BufferedWriter escritor=new BufferedWriter(new FileWriter("codice.txt"));
            escritor.write(mensaje);
            escritor.close();


        }catch (IOException e){
            System.out.println(e);
        }


    }
}
