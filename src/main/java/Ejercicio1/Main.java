package Ejercicio1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int numero = -1;
        String valor = "";
        Scanner scanner = new Scanner(System.in);
        while (numero < 0) {
            System.out.println("introduce un numero:");
            valor = scanner.nextLine();

            try {
                int num = Integer.parseInt(valor);
                if (num < 0) {
                    throw new IllegalArgumentException();
                }
                numero = num;


            } catch (NumberFormatException e) {
                System.out.println("introduzca un numero");
            } catch (IllegalArgumentException e) {
                System.out.println("introduce un numero positivo");
            }


        }
        boolean mayor = false;
        int conteo = 0;
        int bin = 1;
        while (!mayor) {
            conteo++;
            if (bin > numero) {
                mayor = true;
                conteo--;
            } else if (bin == numero) {
                mayor = true;
            } else {
                bin = bin * 2;
            }

        }
        if (conteo < 1) {

        } else {
            NodoBiario[] nodo = new NodoBiario[conteo];

            int valo=1;
            for (int i = nodo.length -1; 0 <= i ; i--) {
                if(i == 0){
                    nodo[i] = new NodoBiario(1,numero);
                }else {
                    valo = valo *2;
                    nodo[i] = new NodoBiario(valo,numero);
                }
            }


            Calculadora calculadora = new Calculadora(nodo);

            for (NodoBiario nbinario : nodo) {
                nbinario.start();
            }


            calculadora.start();

            try {

                calculadora.join();

                for (NodoBiario nbiario : nodo) {
                    nbiario.join();
                }

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Programa finalizado.");
        }
    }
}