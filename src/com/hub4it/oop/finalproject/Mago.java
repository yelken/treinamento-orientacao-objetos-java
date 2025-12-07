package com.hub4it.oop.finalproject;

public class Mago extends Personagem {
    
    private int mana;

    public Mago(String nome) {
        super(nome, 60, 25); // Mago tem menos vida, mas muito dano
        this.mana = 100;
    }

    @Override
    public void atacar(Personagem alvo) {
        if (mana >= 10) {
            System.out.println(this.nome + " lança uma bola de fogo!");
            alvo.receberDano(this.forca);
            mana -= 10;
        } else {
            System.out.println(this.nome + " está sem mana e dá uma cajadada fraca.");
            alvo.receberDano(5);
        }
    }
}

