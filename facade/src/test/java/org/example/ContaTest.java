package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    @Test
    void deveRetornarPendenciaEmprestimosFecharConta() {
        Conta conta = new Conta();
        SetorEmprestimos.getInstancia().addContaPendente(conta);

        assertEquals(false, conta.fecharConta());
    }

    @Test
    void deveRetornarPendenciaInvestimentosFecharConta() {
        Conta conta = new Conta();
        SetorInvestimentos.getInstancia().addContaPendente(conta);

        assertEquals(false, conta.fecharConta());
    }

    @Test
    void deveRetornarPendenciaJuridicoFecharConta() {
        Conta conta = new Conta();
        SetorJuridico.getInstancia().addContaPendente(conta);

        assertEquals(false, conta.fecharConta());
    }

    @Test
    void deveRetornarContaSemPendenciaFecharConta() {
        Conta conta = new Conta();

        assertEquals(true, conta.fecharConta());
    }

}