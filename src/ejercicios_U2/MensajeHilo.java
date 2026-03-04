package ejercicios_U2;

public class MensajeHilo extends Thread{

    private int punto;
    public MensajeHilo(int punto){
        this.punto=punto;
    }

    @Override
    public void run() {
        if (punto==1){
            System.out.println("Hola mundo");
        }
        else if (punto==2) {
            System.out.println("Hola mundo "+getId());
        }
    }

}
