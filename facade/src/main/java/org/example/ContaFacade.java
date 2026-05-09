package org.example;

public class ContaFacade {

    public static boolean verificarPendenciasFechamento(Conta conta) {
        if (SetorInvestimentos.getInstancia().verificarContaComPendencia(conta)) {
            return false;
        }
        if (SetorEmprestimos.getInstancia().verificarContaComPendencia(conta)) {
            return false;
        }
        if (SetorJuridico.getInstancia().verificarContaComPendencia(conta)) {
            return false;
        }
        return true;
    }
}
