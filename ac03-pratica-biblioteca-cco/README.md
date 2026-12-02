# 📚 Avaliação Continuada 03 - Biblioteca Digital 📎

## Orientações Gerais: 🚨

1. Utilize **apenas** tipos **wrapper** para criar atributos e métodos.
2. **Respeite** os nomes de atributos, classes, pacotes e métodos definidos no exercício.
3. Tome **cuidado** com os **argumentos** especificados no exercício. **Não** adicione argumentos
   não solicitados e mantenha a ordem definida no enunciado.
4. Verifique se **não** há **erros de compilação** no projeto antes de enviar.
5. As classes devem seguir as regras de encapsulamento.
6. Os métodos de ordenação devem ser implementados **manualmente** (com algum dos algoritmos vistos
   em aula). **Não** utilize `Collections.sort`, `List.sort`, `Comparator` ou `stream().sorted()`.
7. Os métodos de ordenação **não** podem alterar a ordem da lista original de itens.
8. No final deste enunciado há alguns [snippets de código](#-snippets-de-código) para ajudar na
   implementação.

---

## Sistema de Empréstimos

Olá, desenvolvedor,

Você foi contratado para desenvolver o sistema de uma biblioteca digital.

O acervo possui **livros**, **filmes** e **revistas**. Todos são **itens** do acervo, mas apenas
livros e filmes podem ser **emprestados**. Cada tipo de item calcula o seu preço de um jeito
diferente.

Situações inválidas devem ser comunicadas através de **exceptions**.

Os construtores, getters e setters não estão no diagrama; eles estão descritos no enunciado de cada
classe.

Boa Sorte 🍀

Segue o diagrama com as regras a serem implementadas:

![diagrama.png](diagrama.png)

> Dica: Para facilitar a implementação, siga a ordem das classes do enunciado, começando pelas
> exceptions, depois `Genero`, `Item`, `Emprestavel`, `Revista`, `Livro`, `Filme`, `Usuario` e por
> fim `Biblioteca`.

---

## ⚠️ Exceptions (pacote `school.sptech.exception`)

Configure as exceptions conforme a tabela abaixo:

| Exception                          | Tipo          |
|------------------------------------|---------------|
| `DadoInvalidoException`            | **unchecked** |
| `NaoEncontradoException`           | **unchecked** |
| `EmprestavelIndisponivelException` | **checked**   |

---

## 🎭 Enum `Genero`

* Deve conter apenas getter para o atributo.

Cada gênero possui um **percentual de desconto**
aplicado no preço dos livros. O percentual está em **decimal**, ou seja, `20%` é representado como
`0.2`:

| Constante   | Percentual de desconto |
|-------------|-------------------------|
| `FANTASIA`  | `0.0`                   |
| `ROMANCE`   | `0.1`                   |
| `TERROR`    | `0.0`                   |
| `FICCAO`    | `0.05`                  |
| `BIOGRAFIA` | `0.2`                   |

---

## 📦 Classe `Item`

* Deve conter apenas getters para todos os atributos.

#### Construtor:

* `Item(String titulo, Integer ano, Double precoBase)`

    * Deve lançar `DadoInvalidoException` caso `titulo` seja nulo ou em branco.
    * Deve lançar `DadoInvalidoException` caso `ano` seja menor que `1900`.
    * Deve lançar `DadoInvalidoException` caso `precoBase` seja negativo.
    * Inicia os atributos `titulo`, `ano` e `precoBase`.

#### Métodos:

* `Double calcularPrecoFinal()`: método **abstrato**, que retorna o preço final do item.
* `Double calcularValorReposicao()`: retorna quanto o usuário paga caso perca o item.

    * O valor de reposição é **3 vezes** o preço final do item.
    * Itens **anteriores a 1950** são considerados raros e custam **5 vezes** o preço final.
    * Exemplos:
        * revista de `2019` com preço final `30.0` → `90.0`;
        * livro de `1900` com preço final `36.0` → `180.0`.

---

## 🔁 Interface `Emprestavel`

Contrato dos itens que podem ser emprestados:

| Método                                | Descrição                                                                 |
|---------------------------------------|---------------------------------------------------------------------------|
| `String getTitulo()`                  | Retorna o título do item.                                                 |
| `Integer getTotalEmprestimos()`       | Retorna quantas vezes o item já foi emprestado.                           |
| `Boolean estaEmprestado()`            | Retorna `true` se o item não estiver disponível para empréstimo.          |
| `void emprestar()`                    | Marca o item como emprestado. Deve declarar `throws EmprestavelIndisponivelException`. |

---

## 📰 Classe `Revista`

* Deve conter apenas getters para todos os atributos.

#### Construtor:

* `Revista(String titulo, Integer ano, Double precoBase, Integer edicao)`

    * Inicia os atributos `titulo`, `ano`, `precoBase` e `edicao`.

#### Métodos:

* `Double calcularPrecoFinal()`

    * Edições **comemorativas** (`edicao` múltipla de `100`: 100, 200, 300…) custam **20% a mais**
      que o preço base.
    * Nos demais casos, o preço final é o próprio preço base.
    * Exemplos com preço base `30.0`:
        * edição `200` → `36.0`;
        * edição `45` → `30.0`.

---

## 📖 Classe `Livro`

* Deve conter apenas getters para todos os atributos, **exceto** `emprestado`, que é lido pelo
  método `estaEmprestado()`.

#### Construtor:

* `Livro(String titulo, Integer ano, Double precoBase, String autor, Genero genero)`

    * Inicia os atributos `titulo`, `ano`, `precoBase`, `autor` e `genero`.
    * Inicia `emprestado` como `false` e `totalEmprestimos` como `0`.

#### Métodos:

* `Double calcularPrecoFinal()`

    * Aplica o desconto do gênero do livro no preço base.
    * Livros **populares**, com **mais de 10** empréstimos, custam **10% a mais** sobre o valor já
      com o desconto do gênero.
    * Exemplos:
        * `"Steve Jobs"`, `BIOGRAFIA`, preço base `60.0`, 3 empréstimos → `48.0`.
        * `"Duna"`, `FICCAO`, preço base `100.0`, 11 empréstimos → `95.0` + 10% → `104.5`.

* `void emprestar()`

    * Caso o livro já esteja emprestado, deve lançar `EmprestavelIndisponivelException`.
    * Caso contrário, marca o livro como emprestado e soma **1** em `totalEmprestimos`.

---

## 🎬 Classe `Filme`

A biblioteca possui **várias cópias** de cada filme, e cada cópia pode ser emprestada para um usuário.

* Deve conter apenas getters para todos os atributos.

#### Construtor:

* `Filme(String titulo, Integer ano, Double precoBase, String diretor, Integer duracaoMinutos, Integer copias)`

    * Inicia os atributos `titulo`, `ano`, `precoBase`, `diretor`, `duracaoMinutos` e `copias`.
    * Inicia `copiasEmprestadas` e `totalEmprestimos` como `0`.

#### Métodos:

* `Double calcularPrecoFinal()`

    * Filmes com **mais de 120 minutos** custam **10% a mais** que o preço base.
    * Nos demais casos, o preço final é o próprio preço base.
    * Exemplos com preço base `30.0`:
        * `169` minutos → `33.0`;
        * `120` minutos → `30.0`.

* `Boolean estaEmprestado()`

    * Retorna `true` quando **todas** as cópias estiverem emprestadas, ou seja, quando
      `copiasEmprestadas` tiver a mesma quantidade de `copias`.
    * Exemplo: filme com `2` cópias → com `1` emprestada retorna `false`; com `2` emprestadas
      retorna `true`.

* `void emprestar()`

    * Caso **todas** as cópias já estejam emprestadas, deve lançar
      `EmprestavelIndisponivelException`.
    * Caso contrário, empresta uma cópia (soma **1** em `copiasEmprestadas`) e soma **1** em
      `totalEmprestimos`.

---

## 🧑 Classe `Usuario`

* Deve conter apenas getters para todos os atributos.

#### Construtor:

* `Usuario(String nome)`

    * Inicia o atributo `nome`.
    * Inicia a lista `itensEmprestados` (`List<Emprestavel>`) vazia.

#### Métodos:

* `void adicionarEmprestimo(Emprestavel emprestavel)`: adiciona o item na lista de empréstimos.

---

## 🏛️ Classe `Biblioteca`

* Deve conter apenas getters para todos os atributos.

#### Construtor:

* `Biblioteca(String nome)`

    * Inicia o atributo `nome` e as listas `itens` e `usuarios` vazias.

#### Métodos:

* `void cadastrarUsuario(Usuario usuario)`

    * Adiciona o usuário no final da lista.

---

* `void adicionarItem(Item item)`

    * Deve lançar `DadoInvalidoException` caso já exista um item com o mesmo título (ignorando
      maiúsculas e minúsculas).
    * Adiciona o item no final da lista.

---

* `List<Emprestavel> buscarDisponiveis()`

    * Retorna os itens que são **emprestáveis** e **não** estão emprestados, na ordem da lista.

---

* `List<Item> ordenarPorPrecoFinal()`

    * Retorna uma **nova lista** com os itens ordenados do **menor** para o **maior** preço final.
    * A lista original de itens **não** deve ser alterada.

---

* `Boolean emprestar(String titulo, String nomeUsuario)`

    * Deve validar os critérios abaixo **nesta ordem**, antes de tentar emprestar o item:
        1. Deve lançar `NaoEncontradoException` caso o usuário não exista.
        2. Deve lançar `NaoEncontradoException` caso o item não exista.
        3. Deve lançar `DadoInvalidoException` caso o item **não** seja emprestável.
        4. Deve lançar `DadoInvalidoException` caso o usuário **já** esteja com **R\$ 300,00 ou mais**
           em itens, somando o **valor de reposição** de cada item que está com ele:

           | Reposição dos itens que já estão com o usuário | Resultado               |
           |------------------------------------------------|-------------------------|
           | R\$ 250,00                                     | pode emprestar          |
           | R\$ 300,00                                     | `DadoInvalidoException` |
           | R\$ 420,00                                     | `DadoInvalidoException` |

    * A busca do usuário (pelo nome) e do item (pelo título) deve ignorar maiúsculas e minúsculas.
    * Deve emprestar o item. Para isso:
        * o item deve ser **emprestado** (somando 1 no seu total de empréstimos);
        * o item deve ser **adicionado** na lista de empréstimos do usuário.
    * Retorna `true` quando o item for emprestado.
    * Caso o item esteja indisponível, **não** deve lançar `EmprestavelIndisponivelException`:
      deve retornar `false` e nada deve ser alterado.

---

* `List<Item> gerarRankingFaturamento()`

    * Retorna um ranking **apenas** com os itens **emprestáveis**.
    * O **faturamento** de um item emprestável é o seu total de empréstimos multiplicado pelo seu
      preço final.
    * O ranking é ordenado do **maior** para o **menor** faturamento.
    * Em caso de empate, ordene pelo título (A → Z), ignorando maiúsculas e minúsculas.
    * Exemplo: `O Hobbit` (2 empréstimos × `50.0` = `100.0`), `Toy Story` (5 × `20.0` = `100.0`) e
      `Shrek` (2 × `21.0` = `42.0`) → `O Hobbit`, `Toy Story`, `Shrek`.

---

## 💡 Snippets de código

Os trechos abaixo podem ser utilizados para facilitar a implementação.

### Iterar uma lista com for tradicional

```java
for (int i = 0; i < filmes.size(); i++) {
    Filme filme = filmes.get(i);
    System.out.println(filme);
}
```

### Iterar uma lista com enhanced for

```java
for (Filme filme : filmes) {
    System.out.println(filme);
}
```

### Validar `" "` ou `""` com o método `isBlank()`

```java
if (nome.isBlank()) {
    System.out.println("Está vazio");
} else {
    System.out.println("Não está vazio");
}
```

### "Casting" de objetos dentro de uma lista

```java
List<Animal> animais = new ArrayList<>();
animais.add(new Cachorro("Caramelo"));
animais.add(new Gato("Marrom"));

Animal animal = animais.get(0);

if (animal instanceof Cachorro) {
    Cachorro cachorro = (Cachorro) animal;
    cachorro.latir();
}

// Casting com pattern variable
if (animal instanceof Cachorro cachorro) {
    cachorro.latir();
}
```

### Criar uma exception **unchecked**

```java
public class SaldoInvalidoException extends RuntimeException {

    public SaldoInvalidoException(String message) {
        super(message);
    }
}
```

### Criar uma exception **checked**

```java
public class ContaBloqueadaException extends Exception {

    public ContaBloqueadaException(String message) {
        super(message);
    }
}
```

### Comparar textos em ordem alfabética

```java
if ("abacaxi".compareToIgnoreCase("Banana") < 0) {
    System.out.println("Vem antes");
} else {
    System.out.println("Vem depois");
}
```

### Copiar uma lista (sem alterar a original)

```java
List<Filme> copia = new ArrayList<>(filmes);
```
