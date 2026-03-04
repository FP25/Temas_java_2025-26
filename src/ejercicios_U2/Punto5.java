package ejercicios_U2;

public class Punto5 implements Runnable{

    private int chose;
    private Thread hilo;

    public Punto5(int tipo){
        hilo=new Thread(this);
        this.chose=tipo;
        hilo.start();
    }
    @Override
    public void run() {
        String sec="";
        if (chose==1){
            for (int i = 1; i <31; i++) {
                if (i==30){
                    sec+=i;
                }else {
                    sec+=i+",";
                }
            }
            System.out.print(sec);
        }
        else if (chose==2) {
            System.out.println("a, b, c, d, e, f, g, h, i, j, k, l, m, n, ñ, o, p, q, r, s, t, u, v, w, x, y, z");
        }
    }

    public static void main(String[] args) {
        new Punto5(1);
        new Punto5(2);
    }
}
