package com.hub4it.oop.module3;

public class Gato extends Animal {
    
    public Gato(String nome) {
        super(nome);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: Miau!");
    }
}

