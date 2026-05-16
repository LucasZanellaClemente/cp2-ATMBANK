package br.com.fiapbank.atm.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta extends BaseEntity {

    private final Cliente cliente;
    private final ContaAcesso contaAcesso;
    private Dinheiro saldo;
    private StatusConta status;
    private final LocalDate dataAbertura;
    private final List<Movimentacao> movimentacoes;

    protected Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super();
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldoInicial;
        this.status = StatusConta.ATIVA;
        this.dataAbertura = LocalDate.now();
        this.movimentacoes = new ArrayList<>();
    }

    // Template Method - algoritmo fixo de saque
    public final void realizarSaque(Dinheiro valor) {
        verificarSaldo(valor);
        debitarValor(valor);
        aplicarRegraDeTaxa();
    }

    private void verificarSaldo(Dinheiro valor) {
        if (valor == null || !valor.isPositivo()) {
            throw new IllegalArgumentException("Valor de saque deve ser positivo.");
        }
        if (valor.isMaiorQue(saldo)) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
    }

    private void debitarValor(Dinheiro valor) {
        saldo = saldo.subtrair(valor);
        registrarMovimentacao(TipoMovimentacao.SAQUE, valor);
    }

    protected abstract void aplicarRegraDeTaxa();

    public void realizarDeposito(Dinheiro valor) {
        if (valor == null || !valor.isPositivo()) {
            throw new IllegalArgumentException("Valor de depósito deve ser positivo.");
        }
        saldo = saldo.somar(valor);
        registrarMovimentacao(TipoMovimentacao.DEPOSITO, valor);
    }

    protected void registrarMovimentacao(TipoMovimentacao tipo, Dinheiro valor) {
        movimentacoes.add(new Movimentacao(tipo, valor));
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    public StatusConta getStatus() {
        return status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public List<Movimentacao> obterMovimentacoes() {
        return new ArrayList<>(movimentacoes);
    }

    public void aplicarRegraDeTaxa(TipoMovimentacao tipo, Dinheiro valor) {
        saldo = saldo.subtrair(valor);
        registrarMovimentacao(tipo, valor);
    }

    protected void creditarRendimento(Dinheiro valor) {
        saldo = saldo.somar(valor);
        registrarMovimentacao(TipoMovimentacao.RENDIMENTO, valor);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
