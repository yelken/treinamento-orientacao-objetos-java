package com.hub4it.oop.module5;

public class NotebookGamer extends Computador {

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Fechando jogos e desligando Notebook Gamer.");
    }

    @Override
    public void executarPrograma(String programa) {
        if (ligado) {
            System.out.println("Rodando " + programa + " com FPS alto e luzes RGB piscando!");
        } else {
            System.out.println("Ligue o notebook primeiro.");
        }
    }
}

