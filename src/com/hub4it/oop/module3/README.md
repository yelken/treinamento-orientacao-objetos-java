# 🏋️ Exercícios Práticos - Módulo 3: Herança

Vamos expandir a hierarquia de classes. Lembre-se: "É UM".

## 📝 Exercício 3.1: O Reino das Aves
1.  Crie uma classe `Passaro.java` que estende `Animal`.
2.  No construtor, chame o `super(nome)`.
3.  Sobrescreva o método `emitirSom()` para imprimir "Piu Piu" ou "Canto de pássaro".
4.  Crie um método específico `voar()` que imprime "[Nome] está voando alto!".
5.  Instancie um Pássaro no `MainModule3.java` e teste seus métodos.

## 📝 Exercício 3.2: Veículos (Hierarquia Nova)
1.  Crie uma classe base `Veiculo` com atributos `marca` e `ano`. Adicione um método `acelerar()`.
2.  Crie duas subclasses: `Moto` e `Caminhao`.
3.  A `Moto` deve ter um método `empinar()`.
4.  O `Caminhao` deve ter um método `carregarCarga()`.
5.  Teste tudo no `MainModule3.java` (você pode apagar ou comentar o código dos animais se quiser limpar o console, ou apenas adicionar ao final).

---

### 💡 Como rodar?
```bash
./run.sh 3
# ou
docker run --rm -v "$(pwd):/app" java-oop-training ./run.sh 3
```

