package Ejercicio2;

public class Impresora {


 private boolean disponible = false;

    public synchronized void imprimirDocumentos() {


        while (disponible) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }


        disponible = true;



        notifyAll();
    }

    public synchronized void desocupar() {

        while (!disponible) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }


        disponible = false;

        notifyAll();
    }
}
