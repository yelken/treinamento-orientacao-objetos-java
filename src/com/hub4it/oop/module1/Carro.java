package com.hub4it.oop.module1;

/**
 * Módulo 1: Classes e Objetos
 * 
 * Uma CLASSE é como uma planta (blueprint) ou molde.
 * Um OBJETO é a instância concreta criada a partir desse molde.
 */
public class Carro {
    
    // Atributos (O que o objeto TEM)
    String modelo;
    String cor;
    int ano;
    boolean ligado;

    // Construtor: Método especial chamado ao criar o objeto
    public Carro(String modelo, String cor, int ano) {
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.ligado = false; // Começa desligado
    }

    // Métodos (O que o objeto FAZ)
    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println(modelo + " está ligado agora. Vrum vrum!");
        } else {
            System.out.println(modelo + " já estava ligado.");
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println(modelo + " desligou.");
        }
    }

    public void exibirInfo() {
        System.out.println("--- Info do Carro ---");
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
        System.out.println("Ano: " + ano);
        System.out.println("Status: " + (ligado ? "Ligado" : "Desligado"));
        System.out.println("---------------------");
    }
}

