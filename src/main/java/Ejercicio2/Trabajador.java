package Ejercicio2;

public class Trabajador implements Runnable {
    private final Impresora impresora;
    private String usuario;
    private String[] documento = new String[2];;
    public Trabajador(String usuario, String documento1,String documento2 ,Impresora impresor){
        this.usuario=usuario;
        this.documento[0]= documento1;
        this.documento[1]= documento2;
        impresora=impresor;
    }
    @Override
    public void run(){
    for(int h  = 0; h < 2;h ++ ){
    impresora.imprimirDocumentos();
   System.out.println(usuario+" imprimiendo "+documento[h]);
    try {
        Thread.sleep(700);
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
        System.out.println("Fin de la impresion de " + documento[h] + " ("+usuario+")");
    impresora.desocupar();

    }
    }
}
