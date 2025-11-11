package model;

import java.util.ArrayList;

public class Participante {

    private String nome;
    private String cpf;
    private String email;
    private String curso;

    // Relacionamento M-para-M com Evento
    private ArrayList<Evento> eventosInscritos = new ArrayList<>();

    public void addEvento(Evento evento) {
        this.eventosInscritos.add(evento);
    }

    public void removeEvento(Evento evento) {
        this.eventosInscritos.remove(evento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public ArrayList<Evento> getEventosInscritos() {
        return eventosInscritos;
    }

    public void setEventosInscritos(ArrayList<Evento> eventosInscritos) {
        this.eventosInscritos = eventosInscritos;
    }
}