package org.example;

public class SetorEmprestimos extends Setor {

    private SetorEmprestimos() {}

    private static class Holder {
        private static final SetorEmprestimos INSTANCIA = new SetorEmprestimos();
    }

    public static SetorEmprestimos getInstancia() { return Holder.INSTANCIA; }
}