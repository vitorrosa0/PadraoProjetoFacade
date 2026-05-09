package org.example;

public class SetorInvestimentos extends Setor {

    private SetorInvestimentos() {}

    private static class Holder {
        private static final SetorInvestimentos INSTANCIA = new SetorInvestimentos();
    }

    public static SetorInvestimentos getInstancia() { return Holder.INSTANCIA; }
}
