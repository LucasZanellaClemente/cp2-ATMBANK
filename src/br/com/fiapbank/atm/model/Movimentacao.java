package br.com.fiapbank.atm.model;

import java.time.LocalDateTime;

public class Movimentacao {

    private final LocalDateTime dataHora;
    private final TipoMovimentacao tipo;
    private final Dinheiro valor;

    public Movimentacao(TipoMovimentacao tipo, Dinheiro valor) {
        if (tipo == null) throw new IllegalArgumentException("Tipo não pode ser nulo.");
        if (valor == null) throw new IllegalArgumentException("Valor não pode ser nulo.");
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public Dinheiro getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Movimentacao that = (Movimentacao) obj;
        return dataHora.equals(that.dataHora) &&
               tipo == that.tipo &&
               valor.equals(that.valor);
    }

    @Override
    public int hashCode() {
        return dataHora.hashCode() + tipo.hashCode() + valor.hashCode();
    }
}
