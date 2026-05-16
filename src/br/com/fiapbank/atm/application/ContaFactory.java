package br.com.fiapbank.atm.application;

import br.com.fiapbank.atm.model.*;

import java.math.BigDecimal;

public class ContaFactory {

    private static ContaFactory instance;

    private ContaFactory() {}

    public static ContaFactory getInstance() {
        if (instance == null) {
            instance = new ContaFactory();
        }
        return instance;
    }

    public Conta criarContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        return new ContaCorrente(cliente, contaAcesso, saldoInicial);
    }

    public Conta criarContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        return new ContaPoupanca(cliente, contaAcesso, saldoInicial);
    }
}
