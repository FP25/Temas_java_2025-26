package ejercicios_U2;

import java.util.ArrayList;
import java.util.Random;

public class Punto14 {


    public static ArrayList<Integer> llenaArrayConCosas(ArrayList<Integer> array){
        for (int i = 0; i <50_000; i++) {
            Random ran=new Random();
            array.add(ran.nextInt(1,1001));
        }
        return array;
    }

    public static ArrayList<Integer> ordenarModoBurbuja(ArrayList<Integer> arrayDesordenao) {
        int aux = 0;
        for (int i = 0; i < arrayDesordenao.size(); i++) {
            for (int j = 1; j < (arrayDesordenao.size() - i); j++) {
                if (arrayDesordenao.get(j - 1) > arrayDesordenao.get(j)) {
                    aux = arrayDesordenao.get(j - 1);
                    arrayDesordenao.set(j - 1, arrayDesordenao.get(j));
                    arrayDesordenao.set(j, aux);
                }
            }
        }
        return arrayDesordenao;
    }


    public static void main(String[] args) {



        ArrayList<Integer> array1=new ArrayList<>();
        array1=llenaArrayConCosas(array1);

        ArrayList<Integer> array2=new ArrayList<>();
        array2=llenaArrayConCosas(array2);



        long inicio=System.currentTimeMillis();

        ordenarModoBurbuja(array1);
        ordenarModoBurbuja(array2);

        long finala=System.currentTimeMillis();

        long tiempo=(finala-inicio)/1_000;
        System.out.println("El tiempo en que tardo en ordenar fueron "+tiempo);



    }
}
