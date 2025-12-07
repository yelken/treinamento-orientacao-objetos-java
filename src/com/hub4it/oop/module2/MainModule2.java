package com.hub4it.oop.module2;

public class MainModule2 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 2: Encapsulamento ===\n");

        ContaBancaria conta = new ContaBancaria("João Silva", 1000.0);

        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo Inicial: " + conta.getSaldo());

        // Tentar acessar diretamente daria erro de compilação:
        // conta.saldo = 5000; // Erro! É privado.
        
        System.out.println("\nTentando sacar 200...");
        conta.sacar(200);

        System.out.println("\nTentando sacar 2000 (mais do que tem)...");
        conta.sacar(2000);

        System.out.println("\nTentando depositar valor negativo...");
        conta.depositar(-50);
    }
}

