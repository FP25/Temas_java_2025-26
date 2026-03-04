package comenzandoProcesos;

import java.util.Scanner;

public class ejercicio4 {

    public static boolean esPalindromo(String texto){
        int longcadena=texto.length()/2;
        for (int i=0;i<longcadena;i++){
            if (texto.charAt(i)!=texto.charAt(texto.length()-1-i)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        if (args.length==0){
            System.out.println("La cadena esta vacia.");
            System.exit(1);
        }
        else{
            System.out.println("La palabra "+args[0]+" es palindromo: "+(esPalindromo(args[0])));
        }
    }
}
