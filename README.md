
# Lista Duplamente Encadeada Ordenada

Implementação de uma lista duplamente encadeada em Java, com inserção ordenada de números inteiros e remoção de números primos.

## Sobre a atividade

A aplicação gera 1.000 números aleatórios no intervalo de -9999 a 9999, armazena esses valores em um vetor e os insere em uma lista duplamente encadeada, mantendo os elementos em ordem crescente.

O vetor é percorrido em sua ordem original de geração, sem qualquer operação de ordenação.

## Funcionalidades

- Geração de 1.000 números inteiros aleatórios.
- Armazenamento dos números em um vetor.
- Impressão dos números na ordem de geração.
- Inserção ordenada em uma lista duplamente encadeada.
- Impressão da lista em ordem crescente.
- Impressão da lista em ordem decrescente.
- Remoção de todos os números primos.
- Impressão da lista após a remoção.

## Estrutura do projeto

```text
src/
├── No.java
├── ListaDuplamenteEncadeada.java
└── Main.java
```

## Tecnologias utilizadas

- Java
- Apache NetBeans IDE 31
- JDK 26

## Implementação

A estrutura da lista foi desenvolvida manualmente, sem utilização de bibliotecas nativas de coleções do Java.

Cada nó possui três atributos:
- `valor`: armazena o número inteiro.
- `anterior`: referência ao nó anterior.
- `proximo`: referência ao próximo nó.

A inserção é realizada diretamente na posição correta, preservando a ordenação crescente da lista.

## Execução

A execução da aplicação é iniciada pela classe `Main.java`.

---

**Disciplina:** Estrutura de Dados 1  
**Atividade:** Lista Duplamente Encadeada Ordenada
