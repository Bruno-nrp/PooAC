package model;

import java.util.ArrayList;

public class Instrutor extends PessoaResponsavel {

    private String formacao;
    private String areaEspecializacao;

    private ArrayList<Minicurso> minicursos = new ArrayList<>();

    public void addMinicurso(Minicurso minicurso) {
        this.minicursos.add(minicurso);
    }

    public void removeMinicurso(Minicurso minicurso) {
        this.minicursos.remove(minicurso);
    }

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    public String getAreaEspecializacao() {
        return areaEspecializacao;
    }

    public void setAreaEspecializacao(String areaEspecializacao) {
        this.areaEspecializacao = areaEspecializacao;
    }

    public ArrayList<Minicurso> getMinicursos() {
        return minicursos;
    }

    public void setMinicursos(ArrayList<Minicurso> minicursos) {
        this.minicursos = minicursos;
    }
}