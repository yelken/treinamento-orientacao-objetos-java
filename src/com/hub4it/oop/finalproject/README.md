# 🏋️ Exercícios Práticos - Projeto Final (RPG)

Hora de expandir seu jogo!

## 📝 Exercício 6.1: O Arqueiro
1.  Crie uma classe `Arqueiro` que estende `Personagem`.
2.  Atributos: Vida moderada (ex: 80), Força moderada (ex: 20).
3.  Sobrescreva o método `atacar`.
    *   Personalize a mensagem para "dispara uma flecha".

## 📝 Exercício 6.2: Crítico e Esquiva
1.  Na classe `Personagem` (ou nas subclasses), adicione uma lógica de sorte (`Random`).
2.  **Esquiva:** Ao `receberDano`, tenha 10% de chance de não receber dano nenhum e imprimir "Desviou!".
3.  **Crítico:** Ao `atacar`, tenha 20% de chance de causar o dobro do dano.

## 📝 Exercício 6.3: Batalha em Equipe (Desafio Avançado)
1.  Modifique o `MainRPG`.
2.  Em vez de 1x1, crie uma `List<Personagem> herois` e uma `List<Personagem> inimigos`.
3.  Faça um loop onde cada membro da equipe ataca um membro aleatório da equipe oposta até que um time inteiro seja derrotado.

---

### 💡 Como rodar?
```bash
./run.sh rpg
# ou
docker run --rm -v "$(pwd):/app" java-oop-training ./run.sh rpg
```

