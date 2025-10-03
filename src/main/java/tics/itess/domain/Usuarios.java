package tics.itess.domain;

public class Usuarios {
    private String nombre;
    private String numeroControl;
    
    public Usuarios(String nombre, String numeroControl){
        this.nombre = nombre;
        this.numeroControl = numeroControl;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroControl() {
        return numeroControl;
    }

    public void setNumeroControl(String numeroControl) {
        this.numeroControl = numeroControl;
    }
    
}
