# 🏋️ Exercícios Práticos - Módulo 2: Encapsulamento

O objetivo aqui é proteger seus dados e criar regras de negócio.

## 📝 Exercício 2.1: Sistema de RH
1.  Crie uma classe `Funcionario.java` neste pacote.
2.  Atributos privados: `nome` (String) e `salario` (double).
3.  Crie o construtor para inicializar nome e salário.
4.  Crie os Getters para ver os dados.
5.  **Desafio:** Crie um método `aumentarSalario(double porcentagem)`.
    *   Ele deve aumentar o salário baseada na porcentagem informada (ex: 10 para 10%).
    *   Não crie um `setSalario` simples! O salário só deve mudar através de aumento.
6.  Teste no `MainModule2.java`.

## 📝 Exercício 2.2: Melhorando a Conta Bancária
1.  Na classe `ContaBancaria.java`, adicione um atributo privado `limiteChequeEspecial`.
2.  Modifique o método `sacar`:
    *   Agora deve ser possível sacar se o valor for menor ou igual a `(saldo + limiteChequeEspecial)`.
    *   Se usar o limite, avise no console: "Usando Cheque Especial!".
3.  Teste tentar sacar mais do que o saldo, mas dentro do limite.

---

### 💡 Como rodar?
```bash
./run.sh 2
# ou
docker run --rm -v "$(pwd):/app" java-oop-training ./run.sh 2
```

