package com.hub4it.oop.module4;

public class PagamentoCartao extends Pagamento {
    @Override
    public void realizarPagamento() {
        System.out.println("Processando pagamento via Cartão de Crédito...");
    }
}

