package br.com.fiapbank.atm.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ContaPoupanca extends Conta {

    private static final BigDecimal TAXA_RENDIMENTO = new BigDecimal("0.005"); // 0.5%

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        BigDecimal rendimento = getSaldo().getValor()
                .multiply(TAXA_RENDIMENTO)
                .setScale(2, RoundingMode.HALF_UP);
        creditarRendimento(new Dinheiro(rendimento));
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
