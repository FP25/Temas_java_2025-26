package comenzandoProcesos;

public class ejercicio2 {
    public static void main(String[] args) {
        if (args.length==0){
            System.out.println("No hay cadena, la salida es 1");
            System.exit(1);
        }
        for (int i = 0; i < 5; i++) {
            System.out.println(args[0]);
        }
    }
}
