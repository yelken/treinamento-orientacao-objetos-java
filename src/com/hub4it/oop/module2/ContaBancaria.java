package com.hub4it.oop.module2;

/**
 * Módulo 2: Encapsulamento
 * 
 * Encapsulamento é proteger os dados da classe.
 * Usamos 'private' para esconder os dados e métodos públicos (getters/setters) 
 * para acessá-los ou modificá-los de forma controlada.
 */
public class ContaBancaria {
    
    // Atributos privados: Ninguém de fora pode mexer diretamente aqui!
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        // Validação no construtor
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            System.out.println("Erro: Saldo inicial não pode ser negativo. Definindo como 0.");
            this.saldo = 0;
        }
    }

    // Getter: Permite LER o valor
    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    // Métodos de negócio (melhor que apenas Setters simples)
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Erro: Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Erro: Saldo insuficiente ou valor inválido.");
        }
    }
}

