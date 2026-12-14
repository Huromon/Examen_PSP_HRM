package Ejercicio1;



import java.util.Random;

public class Calculadora extends Thread {

    private final NodoBiario[] nodoBiarios;
    private final Random random = new Random();

    public Calculadora(NodoBiario[] nodoBiarios) {
        this.nodoBiarios = nodoBiarios;
    }

    @Override
    public void run() {

        for (NodoBiario nodo : nodoBiarios) {
            nodo.darTurno();
            nodo.esperarCalculo();
            nodo.terminarCalculo();
            nodo.esperarAcabado();
        }

        System.out.println();
    }
}