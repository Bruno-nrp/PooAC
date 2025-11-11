package model;

public class Auditorio extends Local {

    private boolean temSistemaSom;
    private boolean temEstruturaTraducao;

    public boolean isTemSistemaSom() {
        return temSistemaSom;
    }

    public void setTemSistemaSom(boolean temSistemaSom) {
        this.temSistemaSom = temSistemaSom;
    }

    public boolean isTemEstruturaTraducao() {
        return temEstruturaTraducao;
    }

    public void setTemEstruturaTraducao(boolean temEstruturaTraducao) {
        this.temEstruturaTraducao = temEstruturaTraducao;
    }
}