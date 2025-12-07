package com.hub4it.oop.module3;

public class MainModule3 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 3: Herança ===\n");

        Cachorro dog = new Cachorro("Rex");
        Gato cat = new Gato("Felix");

        // Métodos herdados de Animal
        dog.comer();
        cat.comer();

        // Métodos específicos ou sobrescritos
        dog.emitirSom();
        dog.abanarRabo();

        cat.emitirSom();
        // cat.abanarRabo(); // Erro! Gato não tem esse método.
    }
}

