package com.hub4it.oop.module3;

/**
 * Subclasse (Herança)
 * Cachorro "É UM" Animal
 */
public class Cachorro extends Animal {

    public Cachorro(String nome) {
        super(nome); // Chama o construtor da classe pai
    }

    // Sobrescrita de método (vamos ver mais em Polimorfismo, mas já acontece aqui)
    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: Au Au!");
    }

    public void abanarRabo() {
        System.out.println(nome + " está abanando o rabo.");
    }
}

