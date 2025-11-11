package model;

public class Palestra extends Evento {

    private Palestrante palestrante;

    public Palestrante getPalestrante() {
        return palestrante;
    }

    public void setPalestrante(Palestrante palestrante) {
        this.palestrante = palestrante;
    }
}