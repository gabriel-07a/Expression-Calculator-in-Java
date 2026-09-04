# Expression Calculator in Java

Calculadora de expressões matemáticas feita em Java, utilizando o algoritmo **Shunting Yard** para converter expressões infixas em notação pós-fixa (RPN) e avaliá-las.

Este repositório é apenas uma **solução simples de `eval()`** feita com o objetivo de **aprendizado** sobre estruturas de dados (pilhas e filas) e algoritmos de parsing de expressões.

## Operações suportadas

- Soma (`+`), subtração (`-`), multiplicação (`*`), divisão (`/`)
- Exponenciação (`^`)
- Parênteses e números negativos
- Números decimais

## Como usar

```bash
javac src/Main.java src/Resolvedor.java
java -cp src Main
```

Digite a expressão e pressione Enter:

```
(7 * 23 -(4+48*49+(-5/34)) + 43^2)
-345.8529411764707
```
