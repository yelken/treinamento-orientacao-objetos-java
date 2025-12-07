package com.hub4it.oop.module1;

public class MainModule1 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 1: Classes e Objetos ===\n");

        // Instanciando objetos (Criando carros reais a partir do molde)
        Carro carro1 = new Carro("Fusca", "Azul", 1975);
        Carro carro2 = new Carro("Ferrari", "Vermelha", 2024);

        // Usando os objetos
        carro1.exibirInfo();
        carro1.ligar();
        
        System.out.println(); // Pular linha

        carro2.exibirInfo();
        carro2.ligar();
        carro2.desligar();
    }
}

