package br.com.fiapbank.atm.model;

public class ContaAcesso {

    private static final Integer MAXIMO_TENTATIVAS = 3;
    private final String senha;
    private Integer tentativas;
    private Boolean bloqueado;

    public ContaAcesso(String senha) {
        if (senha == null || !senha.matches("^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$")) {
            throw new IllegalArgumentException("Senha inválida. Mínimo 8 caracteres, uma maiúscula, um número e um caractere especial.");
        }
        this.senha = senha;
        this.tentativas = 0;
        this.bloqueado = false;
    }

    public Boolean autenticar(String senhaDigitada) {
        if (bloqueado) {
            return false;
        }
        if (senha.equals(senhaDigitada)) {
            tentativas = 0;
            return true;
        }
        tentativas++;
        if (tentativas >= MAXIMO_TENTATIVAS) {
            bloqueado = true;
        }
        return false;
    }

    public Boolean isBloqueado() {
        return bloqueado;
    }

    public Integer getTentativasRestantes() {
        return MAXIMO_TENTATIVAS - tentativas;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContaAcesso that = (ContaAcesso) obj;
        return senha.equals(that.senha);
    }

    @Override
    public int hashCode() {
        return senha.hashCode();
    }
}
