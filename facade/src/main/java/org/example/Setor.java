package org.example;

import java.util.ArrayList;
import java.util.List;

public abstract class Setor {

    private List<Conta> contasComPendencia = new ArrayList<Conta>();

    public void addContaPendente(Conta conta) {
        this.contasComPendencia.add(conta);
    }

    public boolean verificarContaComPendencia(Conta conta) {
        return this.contasComPendencia.contains(conta);
    }
}
