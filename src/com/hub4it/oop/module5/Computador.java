package com.hub4it.oop.module5;

// Classe Abstrata: Não pode ser instanciada diretamente.
// Serve de base para outras.
public abstract class Computador implements DispositivoEletronico {
    
    protected boolean ligado = false;

    // Implementação comum para todos os computadores
    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Iniciando boot do sistema...");
    }

    // Método abstrato: Obriga as subclasses a dizerem COMO executam programas
    public abstract void executarPrograma(String programa);
}

