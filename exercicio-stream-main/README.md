# Exercício - Catálogo de Jogos 🎮

## Orientações Gerais: 🚨
1. **É obrigatório** utilizar **Stream API** em todos os métodos que precisem percorrer uma coleção.
   **Não** é permitido utilizar `for`, `for-each`, `while` ou `do-while`.
2. Utilize **apenas** tipos **wrapper** para criar atributos e métodos.
3. **Respeite** os nomes de atributos e métodos definidos no exercício.
4. Tome **cuidado** com os **argumentos** especificados no exercício.
   **Não** adicione argumentos não solicitados e mantenha a ordem definida no enunciado.
5. Verifique se **não** há **erros de compilação** no projeto antes de enviar.
6. As classes devem seguir as regras de encapsulamento.
7. Você pode criar **métodos privados auxiliares** nas classes, se achar necessário.
8. Comparações de texto (nome do jogo, nome da plataforma, empresa, desenvolvedora) devem **ignorar** diferenças entre maiúsculas e minúsculas, exceto onde o enunciado disser o contrário.

### Exercício - Catálogo de Jogos

Implemente o seguinte diagrama de classes:

![diagrama.png](diagrama.png)

### Classes já implementadas ✅

As classes abaixo já estão prontas e **não** precisam ser alteradas:

* `Genero` (enum)
* `Plataforma`
* `Dlc` (herda de `Jogo`)
* Construtor, getters e `toString` da classe `Jogo`
* Atributo, construtor e getter da classe `Catalogo`

### Classe `Jogo`

#### Métodos:

* `adicionarPlataforma(Plataforma plataforma)`
  * Adiciona a plataforma ao final da lista `plataformas` do jogo.


* `ehExclusivo()`
  * Retorna `true` se **todas** as plataformas do jogo pertencem à **mesma empresa**, ou `false` caso contrário.
  * A comparação entre as empresas deve ignorar diferenças entre maiúsculas e minúsculas.
  * Se o jogo não possuir nenhuma plataforma, o método deve retornar `false`.
  * Exemplo: um jogo disponível em `PlayStation 4` e `PlayStation 5` (empresa `Sony`) é exclusivo. Um jogo disponível em `PlayStation 5` (`Sony`) e `Xbox Series X` (`Microsoft`) não é.

### Classe `Catalogo`

> **Importante:** todos os métodos de busca devem retornar uma **nova lista**, sem alterar a lista `jogos`.
> Quando nenhum jogo atender ao critério, os métodos que retornam lista devem retornar uma lista vazia.

> Nos métodos que recebem uma `Plataforma` como argumento, considere que duas plataformas são **iguais** quando possuem o mesmo `nome` **e** a mesma `empresa`.

#### Métodos:

* `adicionarJogo(Jogo jogo)`
  * Adiciona o jogo ao final da lista `jogos`.


* `existeJogoDoGenero(Genero genero)`
  * Retorna `true` se existir **pelo menos um** jogo que possua o gênero informado na sua lista de gêneros, ou `false` caso contrário.
  * Se o catálogo estiver vazio, retorna `false`.


* `todosJogosSaoMaisCaroQue(Double precoDeCorte)`
  * Retorna `true` se **todos** os jogos possuem preço **estritamente maior** que o preço de corte, ou `false` caso contrário.
  * Se o catálogo estiver vazio, retorna `true`.


* `buscarJogosMaisBaratosQue(Double precoDeCorte)`
  * Retorna uma lista com os jogos cujo preço é **estritamente menor** que o preço de corte, na ordem em que foram adicionados.


* `buscarJogoPorGenero(Genero genero)`
  * Retorna uma lista com os jogos que possuem o gênero informado, na ordem em que foram adicionados.


* `buscarJogoExclusivo()`
  * Retorna uma lista com os jogos exclusivos, na ordem em que foram adicionados.


* `buscarJogoPorNome(String nome)`
  * Retorna o **primeiro** jogo cujo nome seja igual ao nome informado, ignorando maiúsculas e minúsculas.
  * Se nenhum jogo for encontrado, o método deve retornar `null`.


* `calcularPrecoTotalTodosJogos()`
  * Retorna a soma dos preços de todos os jogos do catálogo.
  * Se o catálogo estiver vazio, retorna `0.0`.


* `calcularMediaPrecoTodosJogos()`
  * Retorna a média dos preços de todos os jogos do catálogo.
  * Se o catálogo estiver vazio, retorna `0.0`.


* `ordenarJogosPorNome()`
  * Retorna uma **nova lista** com todos os jogos ordenados pelo nome, em ordem alfabética crescente, ignorando maiúsculas e minúsculas.
  * A lista `jogos` do catálogo **não** deve ser alterada.


* `buscarDlcPorNome(String nome)`
  * Retorna a **primeira** `Dlc` cujo nome seja igual ao nome informado, ignorando maiúsculas e minúsculas.
  * Se nenhuma DLC for encontrada, o método deve retornar `null`.


* `adicionarDlcNoJogo(String nomeJogo, String nomeDlc, Double precoDlc, String conteudo)`
  * Procura, entre os jogos que **não são DLC**, o primeiro jogo cujo nome seja igual a `nomeJogo` (ignorando maiúsculas e minúsculas).
  * Se encontrar, cria uma nova `Dlc` e a adiciona ao final da lista `jogos`, com os seguintes dados:
    * `nome` e `preco`: os valores `nomeDlc` e `precoDlc` recebidos.
    * `generos`: uma **cópia** da lista de gêneros do jogo.
    * `plataformas`: uma **cópia** da lista de plataformas do jogo.
    * `desenvolvedora`: a mesma do jogo.
    * `conteudo`: o valor recebido.
  * Se nenhum jogo for encontrado, nada deve acontecer.


* `adicionarPlataforma(Plataforma plataforma, List<String> nomeJogos)`
  * Adiciona a plataforma a **todos** os jogos cujo nome esteja presente na lista `nomeJogos` (ignorando maiúsculas e minúsculas).
  * Dica: reaproveite o método `adicionarPlataforma` da classe `Jogo`.


* `removerPlataforma(Plataforma plataforma, List<String> nomeJogos)`
  * Remove a plataforma de **todos** os jogos cujo nome esteja presente na lista `nomeJogos` (ignorando maiúsculas e minúsculas).
  * Os jogos que não possuírem a plataforma não devem ser alterados.


* `buscarJogoPorPlataforma(Plataforma plataforma)`
  * Retorna uma lista com os jogos que estão disponíveis na plataforma informada, na ordem em que foram adicionados.


* `buscarJogoQueTemDlc()` (Desafio 🔥)
  * Retorna uma lista com os jogos (que **não são DLC**) que possuem pelo menos uma DLC.
  * Como a `Dlc` não guarda uma referência ao jogo original, considere que uma `Dlc` pertence a um jogo quando ambos possuem a **mesma desenvolvedora** (ignorando maiúsculas e minúsculas) **e** a **mesma lista de gêneros**.
  * A lista deve respeitar a ordem em que os jogos foram adicionados.


* `top3EmpresasQueMaisTemJogos()` (Desafio 🔥)
  * Retorna o nome das **três desenvolvedoras** que possuem mais jogos no catálogo, da que possui mais jogos para a que possui menos.
  * Em caso de empate na quantidade de jogos, desempate pela ordem alfabética do nome da desenvolvedora.
  * Se houver menos de três desenvolvedoras, retorna apenas as existentes.
  * Se o catálogo estiver vazio, retorna uma lista vazia.


* Deve conter apenas getter para o atributo `jogos`.
