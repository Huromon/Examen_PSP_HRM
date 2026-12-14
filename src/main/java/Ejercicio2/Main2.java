package Ejercicio2;

public class Main2 {
    static void main()  {
        Impresora impresora = new Impresora();
        Trabajador t1 = new Trabajador("Juan","Examen","Hoja de respuestas",impresora);
        Trabajador t2 = new Trabajador("Pedro","Test","Calificaciones",impresora);
        Trabajador t3 = new Trabajador("Marcos","Prueba","Evaluaciones",impresora);
        Trabajador t4 = new Trabajador("Ana","Ejercicos", "Proyectos",impresora);
        Trabajador t5 = new Trabajador("Lucia","Actividades","Ejemplos",impresora);


        t1.run();
        t2.run();
        t3.run();
        t4.run();
        t5.run();
       // lo mismo pasandolos a threads
        Thread tr1 = new Thread(t1);
        Thread tr2 = new Thread(t2);
        Thread tr3 = new Thread(t3);
        Thread tr4 = new Thread(t4);
        Thread tr5 = new Thread(t5);


        tr1.start();
        tr2.start();
        tr3.start();
        tr4.start();
        tr5.start();
         try {
             tr1.join();
             tr2.join();
             tr3.join();
             tr4.join();
             tr5.join();
         }catch (InterruptedException e){
             System.out.println(e.getMessage());
         }



    }
}
