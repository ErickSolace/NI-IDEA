package tics.itess.domain;

public class Portafolio {

    private int id;
    private String alumnado;

    public Portafolio(int id, String alumnado) {
        this.id = id;
        this.alumnado = alumnado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAlumnado() {
        return alumnado;
    }

    public void setAlumnado(String alumnado) {
        this.alumnado = alumnado;
    }
}
