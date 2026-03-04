package ejercicios_U2;

import java.util.ArrayList;

public class Punto1 {
    public static void main(String[] args) {
        //Punto 1 el parametro solo es pa que diga si es el uno o el otro
        MensajeHilo h1 = new MensajeHilo(1);
        MensajeHilo h2 = new MensajeHilo(1);
        MensajeHilo h3 = new MensajeHilo(1);
        MensajeHilo h4 = new MensajeHilo(1);
        MensajeHilo h5 = new MensajeHilo(1);

        /* //Punto 2
        MensajeHilo h1 = new MensajeHilo(2);
        MensajeHilo h2 = new MensajeHilo(2);
        MensajeHilo h3 = new MensajeHilo(2);
        MensajeHilo h4 = new MensajeHilo(2);
        MensajeHilo h5 = new MensajeHilo(2);
         */

        h1.start();
        h2.start();
        h3.start();
        h4.start();
        h5.start();

    }
}
