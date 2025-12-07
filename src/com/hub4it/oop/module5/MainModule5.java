package com.hub4it.oop.module5;

public class MainModule5 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 5: Abstração e Interfaces ===\n");

        // Computador c = new Computador(); // ERRO! Não pode instanciar classe abstrata.

        NotebookGamer meuPC = new NotebookGamer();
        
        meuPC.ligar(); // Método da classe abstrata
        meuPC.executarPrograma("Cyberpunk 2077"); // Implementação concreta
        meuPC.desligar(); // Método da interface implementado
    }
}

