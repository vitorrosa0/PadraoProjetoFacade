package org.example;

public class SetorJuridico extends Setor {

    private SetorJuridico() {}

    private static class Holder {
        private static final SetorJuridico INSTANCIA = new SetorJuridico();
    }

    public static SetorJuridico getInstancia() { return Holder.INSTANCIA; }
}