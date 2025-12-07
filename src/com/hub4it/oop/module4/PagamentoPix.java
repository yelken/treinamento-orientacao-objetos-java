package com.hub4it.oop.module4;

public class PagamentoPix extends Pagamento {
    @Override
    public void realizarPagamento() {
        System.out.println("Gerando QRCode para pagamento via PIX...");
    }
}

