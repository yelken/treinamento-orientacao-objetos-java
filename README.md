# Treinamento Prático: Orientação a Objetos com Java ☕

Bem-vindo ao treinamento prático de POO (Programação Orientada a Objetos). O objetivo deste projeto é desmistificar conceitos que geralmente causam confusão, através de exemplos práticos e executáveis.

## 📂 Estrutura do Treinamento

O código está dividido em 5 Módulos conceituais e 1 Projeto Final.

1.  **Módulo 1: Classes e Objetos**
    *   Entenda a diferença entre o "molde" (Classe) e a "coisa real" (Objeto).
    *   Arquivos: `Carro.java`, `MainModule1.java`
2.  **Módulo 2: Encapsulamento**
    *   Aprenda a proteger seus dados usando `private` e métodos de acesso.
    *   Arquivos: `ContaBancaria.java`, `MainModule2.java`
3.  **Módulo 3: Herança**
    *   Reaproveite código criando hierarquias (Pai e Filho).
    *   Arquivos: `Animal.java`, `Cachorro.java`, `Gato.java`
4.  **Módulo 4: Polimorfismo**
    *   A capacidade de um objeto assumir várias formas. Trate tipos diferentes de forma genérica.
    *   Arquivos: `Pagamento.java`, `PagamentoCartao.java`, `PagamentoPix.java`
5.  **Módulo 5: Abstração e Interfaces**
    *   Defina contratos e modelos que não podem existir sozinhos, mas guiam a implementação.
    *   Arquivos: `DispositivoEletronico.java` (Interface), `Computador.java` (Abstrata)
6.  **Projeto Final: Mini RPG**
    *   Uma batalha entre um Guerreiro e um Mago utilizando todos os conceitos acima.

---

## 🚀 Como Executar com Docker

Para garantir que tudo rode perfeitamente sem precisar instalar Java na sua máquina local, preparamos um ambiente Docker.

### 1. Construir a Imagem (Build)
Abra o terminal na pasta raiz do projeto e execute:

```bash
docker build -t java-oop-training .
```

### 2. Executar os Exercícios

Para executar um módulo, você usa o comando `docker run`. Mapeamos a pasta atual para dentro do container para que você possa **editar o código** e rodar imediatamente sem reconstruir a imagem.

**Sintaxe:**
`docker run --rm -v "caminho/para/pasta:/app" java-oop-training ./run.sh [modulo]`

Como você está no Windows (Git Bash ou PowerShell), use o comando abaixo substituindo `[MODULO]` pelo número (1-5) ou `rpg`.

#### No Git Bash (Windows):
```bash
# Exemplo: Rodar o Módulo 1
docker run --rm -v "/$(pwd):/app" java-oop-training ./run.sh 1

# Exemplo: Rodar o RPG Final
docker run --rm -v "/$(pwd):/app" java-oop-training ./run.sh rpg
```

#### No Command Prompt (CMD) ou PowerShell:
```cmd
docker run --rm -v "%cd%:/app" java-oop-training ./run.sh 1
```

---

## 📝 Resumo dos Conceitos

### 1. Classe vs Objeto
*   **Classe:** É a receita de bolo. Não dá para comer a receita.
*   **Objeto:** É o bolo feito. Você pode fazer vários bolos (objetos) com uma receita (classe).

### 2. Encapsulamento
*   Não deixe qualquer um mexer na sua carteira.
*   Atributos `private` são como cofres.
*   Métodos `public` (getters/setters) são o caixa do banco: eles controlam quem entra e sai.

### 3. Herança (`extends`)
*   O filho herda características do pai.
*   Se `Animal` tem `comer()`, e `Cachorro` estende `Animal`, `Cachorro` também sabe `comer()` automaticamente.

### 4. Polimorfismo
*   Você chama o método `pagar()`. Não importa se é `Pix` ou `Cartao`, o sistema sabe executar o código certo para cada um.
*   Isso elimina milhares de `if/else` no código.

### 5. Interfaces (`implements`) e Classes Abstratas
*   **Interface:** É um contrato. "Se você quer ser um `ControleRemoto`, você TEM que ter um botão `ligar`".
*   **Classe Abstrata:** É um rascunho incompleto. "Todo `Mamifero` mama, mas cada um anda de um jeito diferente, então deixo o método `andar` em aberto".

---

### 💡 Dica de Estudo
Abra os arquivos dentro de `src/` e tente modificar os valores, criar novos métodos ou quebrar o código propositalmente (ex: tentar acessar um atributo privado) para ver o erro acontecer. Essa é a melhor forma de fixar o conceito!

