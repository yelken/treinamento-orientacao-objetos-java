package com.hub4it.oop.module4;

public class MainModule4 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 4: Polimorfismo ===\n");

        // Polimorfismo: A referência é genérica (Pagamento), mas o objeto é específico
        Pagamento p1 = new PagamentoCartao();
        Pagamento p2 = new PagamentoPix();

        // O Java sabe qual método chamar em tempo de execução
        processar(p1);
        processar(p2);
    }

    // Este método aceita QUALQUER forma de pagamento
    // Isso torna o código flexível para novas formas de pagamento no futuro
    public static void processar(Pagamento p) {
        System.out.print("Sistema processando: ");
        p.realizarPagamento();
    }
}

