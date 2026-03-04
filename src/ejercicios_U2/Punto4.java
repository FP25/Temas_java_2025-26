package ejercicios_U2;

public class Punto4 extends Thread{
    private int cont;

    public Punto4(String name,int primNums){
        setName(name);
        this.cont=primNums;
    }

    @Override
    public void run() {
        int aux=0;
        int num=1;
        String secuencia="";
        for (int i = 0;i<cont; i++) {
            if(i==cont-1){
                secuencia+=aux+","+num;
            }
            else {
                secuencia+=aux+","+num+",";
                aux+=num;
                num+=aux;
            }
        }
        System.out.println(secuencia);
    }

    public static void main(String[] args) {
        Punto4 h1=new Punto4("hilo de Fibonacihi",5);
        h1.start();
    }
}
