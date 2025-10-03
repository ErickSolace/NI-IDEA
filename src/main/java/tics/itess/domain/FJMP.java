package tics.itess.domain;

import java.util.ArrayList;
import java.util.List;

public class FJMP {

    private int id;
    private String rol;
    private List<String> alumnadoEvaluado;

    public FJMP(int id, String rol) {
        this.id = id;
        this.rol = rol;
        this.alumnadoEvaluado = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public List<String> getAlumnadoEvaluado() {
        return alumnadoEvaluado;
    }

    public void setAlumnadoEvaluado(List<String> alumnadoEvaluado) {
        this.alumnadoEvaluado = alumnadoEvaluado;
    }

    public void agregarAlumnado(String nombre) {
        this.alumnadoEvaluado.add(nombre);
    }

    public int contarAlumnado() {
        return alumnadoEvaluado.size();
    }
}


    