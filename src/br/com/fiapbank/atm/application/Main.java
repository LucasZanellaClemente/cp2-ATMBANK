package br.com.fiapbank.atm.application;

import br.com.fiapbank.atm.model.*;
import br.com.fiapbank.atm.presentation.TerminalBancarioController;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========== FIAP BANK ATM - BETA ==========");

        // Cadastro do cliente
        System.out.print("Informe seu nome completo: ");
        String nomeCompleto = scanner.nextLine().trim();
        Cliente cliente = new Cliente(nomeCompleto);
        System.out.println("Bem-vindo(a), " + cliente.obterPrimeiroNome() + "!");

        // Criação da senha
        String senha = null;
        while (senha == null) {
            System.out.print("Crie uma senha forte (mín. 8 chars, 1 maiúscula, 1 número, 1 especial): ");
            String tentativa = scanner.nextLine();
            try {
                ContaAcesso teste = new ContaAcesso(tentativa);
                senha = tentativa;
            } catch (IllegalArgumentException e) {
                System.out.println("Senha inválida. " + e.getMessage());
            }
        }

        // Escolha do tipo de conta
        System.out.println("Tipo de conta: [1] Corrente  [2] Poupança");
        System.out.print("Escolha: ");
        Integer tipoConta = scanner.nextInt();
        scanner.nextLine();

        ContaAcesso contaAcesso = new ContaAcesso(senha);
        Dinheiro saldoInicial = new Dinheiro(BigDecimal.ZERO);
        ContaFactory factory = ContaFactory.getInstance();

        Conta conta = tipoConta.equals(2)
                ? factory.criarContaPoupanca(cliente, contaAcesso, saldoInicial)
                : factory.criarContaCorrente(cliente, contaAcesso, saldoInicial);

        // Autenticação
        AutorizacaoService autorizacaoService = new AutorizacaoService(conta);
        Boolean autenticado = false;

        while (!autenticado && !conta.getContaAcesso().isBloqueado()) {
            System.out.print("Digite sua senha: ");
            String senhaDigitada = scanner.nextLine();
            autenticado = autorizacaoService.autorizar(senhaDigitada);
            if (!autenticado) {
                if (conta.getContaAcesso().isBloqueado()) {
                    System.out.println("Conta bloqueada após 3 tentativas inválidas.");
                } else {
                    System.out.println("Senha incorreta. Tentativas restantes: " +
                            conta.getContaAcesso().getTentativasRestantes());
                }
            }
        }

        if (autenticado) {
            ContaService contaService = new ContaService(conta);
            TerminalBancarioController terminal = new TerminalBancarioController(contaService, autorizacaoService);
            terminal.exibirMenuPrincipal();
        }

        scanner.close();
    }
}
