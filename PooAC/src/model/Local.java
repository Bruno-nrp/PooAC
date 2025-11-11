package model;

import java.util.ArrayList;

public abstract class Local {

    private String nomeIdentificador;
    private int capacidadeMaxima;
    private String blocoPredio;

    private ArrayList<Evento> eventos = new ArrayList<>();

    public void addEvento(Evento evento) {
        this.eventos.add(evento);
    }

    public void removeEvento(Evento evento) {
        this.eventos.remove(evento);
    }

    public String getNomeIdentificador() {
        return nomeIdentificador;
    }

    public void setNomeIdentificador(String nomeIdentificador) {
        this.nomeIdentificador = nomeIdentificador;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public String getBlocoPredio() {
        return blocoPredio;
    }

    public void setBlocoPredio(String blocoPredio) {
        this.blocoPredio = blocoPredio;
    }

    public ArrayList<Evento> getEventos() {
        return eventos;
    }

    public void setEventos(ArrayList<Evento> eventos) {
        this.eventos = eventos;
    }
}