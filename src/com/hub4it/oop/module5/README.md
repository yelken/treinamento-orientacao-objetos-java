# 🏋️ Exercícios Práticos - Módulo 5: Abstração e Interfaces

Interfaces definem capacidades. Classes abstratas definem templates.

## 📝 Exercício 5.1: Smartphone
1.  Crie uma classe `Smartphone` que estenda `Computador` (afinal, é um mini computador!).
2.  Implemente os métodos obrigatórios (`executarPrograma`).
    *   Faça ele imprimir algo como "Abrindo app [programa] no celular...".
3.  Sobrescreva também `ligar()` se quiser algo personalizado.
4.  Teste no `MainModule5.java` tratando-o como um `DispositivoEletronico`.

## 📝 Exercício 5.2: Nova Interface - Conectavel
1.  Crie uma interface chamada `Conectavel.java`.
    *   Defina o método: `void conectarNaWifi(String senha);`
2.  Faça com que seu `NotebookGamer` (e o `Smartphone` se criou) implementem `Conectavel` ALÉM de estender `Computador`.
    *   `public class NotebookGamer extends Computador implements Conectavel { ... }`
3.  Implemente o método `conectarNaWifi` nas classes.
4.  No Main, chame esse método.

---

### 💡 Como rodar?
```bash
./run.sh 5
# ou
docker run --rm -v "$(pwd):/app" java-oop-training ./run.sh 5
```

