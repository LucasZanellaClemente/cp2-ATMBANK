package br.com.fiapbank.atm.presentation;

import br.com.fiapbank.atm.application.AutorizacaoService;
import br.com.fiapbank.atm.application.ContaService;
import br.com.fiapbank.atm.model.Dinheiro;
import br.com.fiapbank.atm.model.Movimentacao;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class TerminalBancarioController {

    private final ContaService contaService;
    private final AutorizacaoService autorizacaoService;
    private final Scanner scanner;

    public TerminalBancarioController(ContaService contaService, AutorizacaoService autorizacaoService) {
        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenuPrincipal() {
        Integer opcao = 0;
        while (!opcao.equals(5)) {
            System.out.println("\n========== FIAP BANK ATM ==========");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Fazer Saque");
            System.out.println("[4] Histórico de Movimentações");
            System.out.println("[5] Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> exibirSaldo();
                case 2 -> realizarDeposito();
                case 3 -> realizarSaque();
                case 4 -> exibirMovimentacoes();
                case 5 -> System.out.println("Obrigado por usar o FIAP Bank. Até logo!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: " + contaService.obterSaldo());
    }

    public void exibirMovimentacoes() {
        List<Movimentacao> movimentacoes = contaService.obterMovimentacoes();
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação encontrada.");
            return;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("\n===== HISTÓRICO DE MOVIMENTAÇÕES =====");
        for (Movimentacao m : movimentacoes) {
            System.out.println(m.getDataHora().format(formatter) +
                    " | " + m.getTipo() +
                    " | " + m.getValor());
        }
    }

    public void realizarSaque() {
        System.out.print("Informe o valor do saque: R$ ");
        BigDecimal valor = scanner.nextBigDecimal();
        try {
            contaService.realizarSaque(new Dinheiro(valor));
            System.out.println("Saque realizado com sucesso! Saldo atual: " + contaService.obterSaldo());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void realizarDeposito() {
        System.out.print("Informe o valor do depósito: R$ ");
        BigDecimal valor = scanner.nextBigDecimal();
        try {
            contaService.realizarDeposito(new Dinheiro(valor));
            System.out.println("Depósito realizado com sucesso! Saldo atual: " + contaService.obterSaldo());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
