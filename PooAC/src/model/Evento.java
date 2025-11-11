package model;

import java.util.ArrayList;

public abstract class Evento {

    private String titulo;
    private String data;
    private int duracaoHoras;
    private double orcamento;

    private Local local;

    private ArrayList<Participante> participantes = new ArrayList<>();

    public void addParticipante(Participante participante) {
        this.participantes.add(participante);
    }

    public void removeParticipante(Participante participante) {
        this.participantes.remove(participante);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    public void setDuracaoHoras(int duracaoHoras) {
        this.duracaoHoras = duracaoHoras;
    }

    public double getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(double orcamento) {
        this.orcamento = orcamento;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(ArrayList<Participante> participantes) {
        this.participantes = participantes;
    }
}