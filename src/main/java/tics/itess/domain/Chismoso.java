package tics.itess.domain;

public class Chismoso {

    private String nombre;
    private String tipoRelacion;
    private String correo;

    public Chismoso(String nombre, String tipoRelacion, String correo) {
        this.nombre = nombre;
        this.tipoRelacion = tipoRelacion;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoRelacion() {
        return tipoRelacion;
    }

    public void setTipoRelacion(String tipoRelacion) {
        this.tipoRelacion = tipoRelacion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}