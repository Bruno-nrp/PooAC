package model;

public class Sala extends Local {

    private String numeroSala;
    private boolean temEquipamentoMultimidia;

    public String getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(String numeroSala) {
        this.numeroSala = numeroSala;
    }

    public boolean isTemEquipamentoMultimidia() {
        return temEquipamentoMultimidia;
    }

    public void setTemEquipamentoMultimidia(boolean temEquipamentoMultimidia) {
        this.temEquipamentoMultimidia = temEquipamentoMultimidia;
    }
}