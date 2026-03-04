import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sn = new Scanner(System.in);

    public static void mostrarArraylist(ArrayList<ArrayList<Integer>> matriz) {
        for (int i = 0; i < matriz.size(); i++) {
            System.out.println(matriz.get(i));
        }
    }


    public static ArrayList<Integer> agredaDeLantero(int numero_alineacion) {

        ArrayList<Integer> filaDelanteros = new ArrayList<>();
        int camiseta;
        for (int j = 0; j < 5; j++) {
            if (j<numero_alineacion) {
                System.out.println("Ingrese el numero de camiseta del "+ (j+1) +"ª delantero.");
                camiseta = sn.nextInt();
                filaDelanteros.add(camiseta);
            }
            else {
                filaDelanteros.add(0);
            }
        }

        return filaDelanteros;

    }

    public static ArrayList<Integer> agredaDefensa(int numero_alineacion) {

        ArrayList<Integer> filaDefensas = new ArrayList<>();
        int camiseta;
        for (int j = 0; j < 5; j++) {
            if (j<numero_alineacion) {
                System.out.println("Ingrese el numero de camiseta del "+ (j+1) +"ª defensa.");
                camiseta = sn.nextInt();
                filaDefensas.add(camiseta);
            }
            else {
                filaDefensas.add(0);
            }
        }

        return filaDefensas;

    }

    public static ArrayList<Integer> agredaMediocampo(int numero_alineacion) {

        ArrayList<Integer> filaMediocampo = new ArrayList<>();
        int camiseta;
        for (int j = 0; j < 5; j++) {
            if (j<numero_alineacion) {
                System.out.println("Ingrese el numero de camiseta del "+ (j+1) +"ª medio campista.");
                camiseta = sn.nextInt();
                filaMediocampo.add(camiseta);
            }
            else {
                filaMediocampo.add(0);
            }
        }

        return filaMediocampo;
    }

    public static ArrayList<Integer> agredaPortero() {

        ArrayList<Integer> filaPortero = new ArrayList<>();
        for (int j = 0; j < 5; j++) {
            if (j==2) {
                filaPortero.add(1);
            }
            else {
                filaPortero.add(0);
            }
        }

        return filaPortero;
    }

    public static void bidimensional() {
        ArrayList<ArrayList<Integer>> matiz = new ArrayList<>();
        int l = 5; // Esto parece raro, pero es muy inportante ya que sin esto y usando .size no sirve.

        for (int i = 0; i < l; i++) {
            matiz.add(new ArrayList<Integer>());
            for (int j = 0; j < l; j++) {
                if (j == l - i - 1) {
                    matiz.get(i).add(1);
                } else {
                    matiz.get(i).add(0);
                }

            }
        }
        mostrarArraylist(matiz);
    }

    public static boolean comprobarAlineacion(int del,int med,int def){
        int suma=del+med+def;
        if (suma>10){
            System.out.println("Mano no hay en un partido mas de 10 jugadores.");
            return false;
        }
        return true;
    }


    public static void main(String[] args) {


        ArrayList<ArrayList<Integer>> tualineacion = new ArrayList<>();

        System.out.println("Que alineacion vas a utilizar?");
        int alineacionElegida = sn.nextInt();
        int defensa = alineacionElegida / 100;
        int centro = (alineacionElegida / 10) - (defensa * 10);
        int delantero = alineacionElegida % 10;

        if (comprobarAlineacion(delantero, centro, defensa)) {
            tualineacion.add(agredaDeLantero(delantero));
            tualineacion.add(agredaMediocampo(centro));
            tualineacion.add(agredaDefensa(defensa));
            tualineacion.add(agredaPortero());
        }

        mostrarArraylist(tualineacion);

    }
}