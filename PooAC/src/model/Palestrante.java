package model;

import java.util.ArrayList;

public class Palestrante {

    private String nome;
    private String email;
    private String instituicao;

    private ArrayList<Palestra> palestras = new ArrayList<>();

    public void addPalestra(Palestra palestra) {
        this.palestras.add(palestra);
    }

    public void removePalestra(Palestra palestra) {
        this.palestras.remove(palestra);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public ArrayList<Palestra> getPalestras() {
        return palestras;
    }

    public void setPalestras(ArrayList<Palestra> palestras) {
        this.palestras = palestras;
    }
}