package org.example;

public class Conta {

    public boolean fecharConta() {
        return ContaFacade.verificarPendenciasFechamento(this);
    }
}
