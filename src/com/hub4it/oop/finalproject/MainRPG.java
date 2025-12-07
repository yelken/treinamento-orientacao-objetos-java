package com.hub4it.oop.finalproject;

import java.util.Random;

public class MainRPG {
    public static void main(String[] args) {
        System.out.println("=== PROJETO FINAL: Batalha RPG ===\n");

        Personagem heroi = new Guerreiro("Aragorn");
        Personagem inimigo = new Mago("Saruman");

        System.out.println("A batalha começa entre " + heroi.getNome() + " e " + inimigo.getNome() + "!");

        int turno = 1;
        while (heroi.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n--- Turno " + turno + " ---");
            
            // Turno do Herói
            heroi.atacar(inimigo);
            
            if (!inimigo.estaVivo()) break;

            // Turno do Inimigo (Simplesmente ataca de volta)
            inimigo.atacar(heroi);

            turno++;
            
            // Pausa dramática simulada (opcional, pode ser removida se for muito lento)
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }

        System.out.println("\n=== FIM DA BATALHA ===");
        if (heroi.estaVivo()) {
            System.out.println("O herói " + heroi.getNome() + " venceu!");
        } else {
            System.out.println("O inimigo " + inimigo.getNome() + " venceu!");
        }
    }
}

