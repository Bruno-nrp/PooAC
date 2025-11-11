package model;

import java.util.ArrayList;

public class Minicurso extends Evento {

    private int cargaHoraria;
    private ArrayList<String> materiaisApoio = new ArrayList<>();

    private ArrayList<Instrutor> instrutores = new ArrayList<>();

    public void addMaterialApoio(String material) {
        this.materiaisApoio.add(material);
    }

    public void removeMaterialApoio(String material) {
        this.materiaisApoio.remove(material);
    }

    public void addInstrutor(Instrutor instrutor) {
        this.instrutores.add(instrutor);
    }

    public void removeInstrutor(Instrutor instrutor) {
        this.instrutores.remove(instrutor);
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public ArrayList<String> getMateriaisApoio() {
        return materiaisApoio;
    }

    public void setMateriaisApoio(ArrayList<String> materiaisApoio) {
        this.materiaisApoio = materiaisApoio;
    }

    public ArrayList<Instrutor> getInstrutores() {
        return instrutores;
    }

    public void setInstrutores(ArrayList<Instrutor> instrutores) {
        this.instrutores = instrutores;
    }
}