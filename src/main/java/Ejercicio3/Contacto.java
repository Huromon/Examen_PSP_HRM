package Ejercicio3;

public class Contacto {
    private String nombre;
    private String telefono;
    public Contacto(String nombre,String telefono){
        this.nombre=nombre;
        this.telefono=telefono;
    }
    @Override
    public String toString(){
        return nombre + " - Telefono: "+telefono +";";
    }

    public String getNombre() {
        return nombre;
    }

}
