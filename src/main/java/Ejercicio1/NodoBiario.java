package Ejercicio1;

public class NodoBiario extends Thread{
    static String nBinario="";
    static int Numero = 0;
    private int valor;
    private boolean turno = false;
    private boolean calculando = false;
    private boolean calculoTerminado = false;
    private boolean acabado = false;

    public NodoBiario(int valor , int numero){
        this.valor = valor;
        Numero=numero;
    }
    @Override
    public void run() {

        synchronized (this) {


            while (!turno) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            if((Numero - valor)<0){
                System.out.print("0");
            }else {
                Numero = Numero-valor;
                System.out.print(1);
            }

            calculando = true;
            notify();


            while (!calculoTerminado) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }


            acabado = true;
            notify();
        }
    }

    public synchronized void darTurno() {
        turno = true;
        notify();
    }

    public synchronized void esperarCalculo() {

        while (!calculando) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public synchronized void terminarCalculo() {
        calculoTerminado = true;
        notify();
    }

    public synchronized void esperarAcabado() {

        while (!acabado) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}