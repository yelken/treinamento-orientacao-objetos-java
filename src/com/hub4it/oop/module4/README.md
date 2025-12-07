# 🏋️ Exercícios Práticos - Módulo 4: Polimorfismo

A arte de tratar objetos diferentes da mesma maneira.

## 📝 Exercício 4.1: Boleto Bancário
1.  Crie uma nova classe `PagamentoBoleto` que estende `Pagamento`.
2.  Sobrescreva o método `realizarPagamento()`.
    *   Faça ele imprimir: "Gerando código de barras para boleto...".
3.  No `MainModule4.java`, instancie essa nova forma de pagamento.
4.  Passe essa instância para o método `processar(Pagamento p)`.
    *   Veja como o método `processar` aceita seu novo boleto sem precisar mudar nenhuma linha de código dele!

## 📝 Exercício 4.2: Calculadora de Área (Polimorfismo com Retorno)
Este é um desafio extra!
1.  Crie uma classe `Forma` com um método `calcularArea()` que retorna 0.0.
2.  Crie `Quadrado` (com atributo lado) e `Circulo` (com atributo raio) estendendo `Forma`.
3.  Sobrescreva `calcularArea()` em cada um com a fórmula correta.
4.  Crie uma lista ou array de `Forma` no Main contendo quadrados e círculos.
5.  Percorra a lista imprimindo a área de cada um.

---

### 💡 Como rodar?
```bash
./run.sh 4
# ou
docker run --rm -v "$(pwd):/app" java-oop-training ./run.sh 4
```

