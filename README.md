# 🏧 FIAP Bank ATM — Checkpoint 2

> Refatoração orientada a objetos do Caixa Eletrônico FIAP Bank, seguindo os pilares de **OOP**, **Domain-Driven Design (DDD)** e padrões de projeto clássicos.

---

## 📋 Sobre o Projeto

Este projeto é a evolução (versão **Beta**) do ATM desenvolvido no Checkpoint 1. O sistema foi completamente refatorado saindo de um modelo procedural para uma arquitetura profissional em camadas, com separação clara de responsabilidades e aplicação de padrões de mercado.

**Disciplina:** Domain Driven Design - Java  
**Curso:** Engenharia de Software — FIAP  
**Professor:** Eduardo dos Santos Ramos  
**Turma:** 2ESPG

---

## 🏗️ Arquitetura em Camadas (DDD)

```
src/
└── br/
    └── com/
        └── fiapbank/
            └── atm/
                ├── presentation/   → Interface com o usuário (Scanner, System.out)
                ├── application/    → Orquestração (Main, Services, Factory)
                ├── model/          → Domínio puro (Entidades, Value Objects, Regras)
                └── infrastructure/ → Repositórios em memória (extensível)
```

### Regras de dependência entre camadas
- `presentation` depende de `application`
- `application` depende de `model`
- `model` **não depende de ninguém** — zero Scanner, zero console
- Nenhuma camada usa tipos primitivos (`int`, `double`, `boolean`) — apenas **Wrapper Classes** e `BigDecimal`

---

## 🧩 Diagrama de Classes (Resumo)

```
BaseEntity (abstract)
│   UUID id
│   LocalDate dataCriacao
│
├── Cliente (Entity)
│       String nomeCompleto
│
└── Conta (abstract)
    │   Cliente cliente
    │   ContaAcesso contaAcesso
    │   Dinheiro saldo
    │   List<Movimentacao> movimentacoes
    │   + realizarSaque()  ← Template Method
    │   # aplicarRegraDeTaxa()  ← abstract
    │
    ├── ContaCorrente  → cobra R$ 2,50 de TAXA por saque
    └── ContaPoupanca  → credita 0,5% de RENDIMENTO por saque

Value Objects
├── Dinheiro         → encapsula BigDecimal
├── Movimentacao     → data/hora, tipo, valor
└── ContaAcesso      → senha, tentativas, bloqueio
```

---

## 🎯 Padrões de Projeto Aplicados

| Padrão | Onde | Descrição |
|--------|------|-----------|
| **Template Method** | `Conta.realizarSaque()` | Algoritmo fixo: validar → debitar → aplicar taxa específica |
| **Singleton** | `ContaFactory` | Garante uma única instância da fábrica em memória |
| **Factory** | `ContaFactory` | Cria `ContaCorrente` ou `ContaPoupanca` via método centralizado |

---

## ⚙️ Funcionalidades

### Cadastro e Autenticação
- Registro de nome completo do cliente
- Criação de senha forte (mín. 8 chars, 1 maiúscula, 1 número, 1 especial)
- Login com até **3 tentativas** — conta bloqueada após errar 3 vezes

### Menu Principal
| Opção | Funcionalidade |
|-------|---------------|
| `[1]` | Consultar Saldo |
| `[2]` | Fazer Depósito |
| `[3]` | Fazer Saque |
| `[4]` | Histórico de Movimentações |
| `[5]` | Sair |

### Regras de Negócio
- **ContaCorrente:** desconta R$ 2,50 de taxa a cada saque (registrada como `TAXA`)
- **ContaPoupanca:** credita 0,5% de rendimento sobre o saldo a cada saque (registrada como `RENDIMENTO`)
- Depósito e saque com valor inválido lançam exceção — a própria `Conta` impede a ação
- Histórico exibe: Data/Hora formatada | Tipo | Valor

---

## 🚀 Como Executar

### Pré-requisitos
- Java 17+ instalado
- IntelliJ IDEA (recomendado)

### Passos
1. Clone o repositório:
```bash
git clone https://github.com/LucasZanellaClemente/fiap-ddd-java-checkpoint2-atm.git
```

2. Abra no IntelliJ IDEA como projeto Java

3. Marque a pasta `src` como **Sources Root** (botão direito → Mark Directory as → Sources Root)

4. Execute a classe `Main` em `br.com.fiapbank.atm.application`

---

## 📁 Estrutura de Arquivos

```
src/br/com/fiapbank/atm/
│
├── model/
│   ├── BaseEntity.java         ← Classe abstrata base (UUID + dataCriacao)
│   ├── Cliente.java            ← Entidade cliente
│   ├── ContaAcesso.java        ← Value Object: senha e autenticação
│   ├── Dinheiro.java           ← Value Object: encapsula BigDecimal
│   ├── Movimentacao.java       ← Value Object: registro de transação
│   ├── Conta.java              ← Classe abstrata com Template Method
│   ├── ContaCorrente.java      ← Aplica taxa de saque
│   ├── ContaPoupanca.java      ← Aplica rendimento
│   ├── TipoMovimentacao.java   ← Enum: DEPOSITO, SAQUE, TAXA, RENDIMENTO
│   └── StatusConta.java        ← Enum: ATIVA, BLOQUEADA, ENCERRADA
│
├── application/
│   ├── Main.java               ← Ponto de entrada da aplicação
│   ├── ContaFactory.java       ← Singleton + Factory
│   ├── ContaService.java       ← Orquestra operações da conta
│   └── AutorizacaoService.java ← Orquestra autenticação
│
├── presentation/
│   └── TerminalBancarioController.java  ← Menu, Scanner, System.out
│
└── infrastructure/
    └── (repositórios em memória — extensível)
```

---

## 🔒 Restrições Arquiteturais Aplicadas

- ✅ Zero tipos primitivos — apenas `Integer`, `Double`, `Boolean`, `String`, `BigDecimal`
- ✅ Pasta raiz `src` com pacotes organizados
- ✅ Zero Default Package — todos os arquivos têm `package`
- ✅ Regras de negócio exclusivamente no pacote `model`
- ✅ Scanner e `System.out` exclusivamente em `presentation`
- ✅ `equals()` sobrescrito em todas as entidades e Value Objects

---

## 👤 Autor

**Lucas Zanella Clemente** — FIAP Engenharia de Software  
[GitHub](https://github.com/LucasZanellaClemente)
