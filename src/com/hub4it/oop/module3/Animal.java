package com.hub4it.oop.module3;

/**
 * Classe Base (Superclasse)
 */
public class Animal {
    protected String nome; // protected: visível para filhos

    public Animal(String nome) {
        this.nome = nome;
    }

    public void comer() {
        System.out.println(nome + " está comendo.");
    }

    public void emitirSom() {
        System.out.println(nome + " faz um som genérico.");
    }
}

