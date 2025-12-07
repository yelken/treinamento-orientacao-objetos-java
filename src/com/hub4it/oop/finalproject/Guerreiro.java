package com.hub4it.oop.finalproject;

public class Guerreiro extends Personagem {
    
    public Guerreiro(String nome) {
        super(nome, 100, 15); // Guerreiro tem mais vida
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println(this.nome + " ataca com sua espada!");
        alvo.receberDano(this.forca);
    }
}

