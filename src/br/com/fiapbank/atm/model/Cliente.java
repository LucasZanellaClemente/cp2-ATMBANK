package br.com.fiapbank.atm.model;

public class Cliente extends BaseEntity {

    private final String nomeCompleto;

    public Cliente(String nomeCompleto) {
        super();
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome completo não pode ser vazio.");
        }
        this.nomeCompleto = nomeCompleto.trim();
    }

    public String obterPrimeiroNome() {
        return nomeCompleto.split(" ")[0];
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
