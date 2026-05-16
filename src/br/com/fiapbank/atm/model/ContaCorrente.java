package br.com.fiapbank.atm.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {

    private static final Dinheiro TAXA_SAQUE = new Dinheiro(new BigDecimal("2.50"));

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        aplicarRegraDeTaxa(TipoMovimentacao.TAXA, TAXA_SAQUE);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
