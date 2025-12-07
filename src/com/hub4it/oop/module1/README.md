# 🏋️ Exercícios Práticos - Módulo 1: Classes e Objetos

Agora é sua vez de colocar a mão na massa! Edite o arquivo `MainModule1.java` ou crie novas classes no mesmo pacote para resolver os desafios abaixo.

## 📝 Exercício 1.1: Criando sua Própria Classe
1.  Crie um arquivo chamado `Pessoa.java` dentro deste pacote (`package com.hub4it.oop.module1;`).
2.  Defina os atributos:
    *   `nome` (String)
    *   `idade` (int)
    *   `altura` (double)
3.  Crie um método `apresentar()` que imprime: "Olá, meu nome é [nome] e tenho [idade] anos."
4.  No `MainModule1.java`, instancie duas pessoas diferentes e chame o método `apresentar()` para cada uma.

## 📝 Exercício 1.2: Modificando o Carro
1.  Na classe `Carro.java`, adicione um atributo `velocidadeAtual` (int), iniciando em 0.
2.  Crie um método `acelerar(int valor)` que aumenta a velocidade atual.
3.  Crie um método `frear(int valor)` que diminui a velocidade (não deixe ficar negativa!).
4.  Teste acelerar e frear o seu carro no `MainModule1.java`.

---

### 💡 Como rodar?
Lembre-se, para rodar este módulo após as alterações:
```bash
./run.sh 1
# ou
docker run --rm -v "$(pwd):/app" java-oop-training ./run.sh 1
```

