# Exercício Extra - Loja de Jogos: Persistência com Interface 🎮

## Orientações Gerais: 🚨
1. Utilize **apenas** tipos **wrapper** para criar atributos e métodos.
2. **Respeite** os nomes de atributos, classes, pacotes e métodos definidos no exercício.
3. Tome **cuidado** com os **argumentos** especificados no exercício.
   **Não** adicione argumentos não solicitados e mantenha a ordem definida no enunciado.
4. Verifique se **não** há **erros de compilação** no projeto antes de enviar.
5. As classes devem seguir as regras de encapsulamento.
6. Situações inválidas devem ser comunicadas através de **exceptions**.
7. **Não altere** a classe `ConexaoBanco`.

### Exercício - Loja de Jogos Digitais

Implemente o seguinte diagrama de classes:

![diagrama.png](diagrama.png)

### Exceptions (pacote `school.sptech.exceptions`)

Crie as exceptions conforme a tabela abaixo.

| Exception                       | Tipo          | Quando é lançada                                                       |
|---------------------------------|---------------|------------------------------------------------------------------------|
| `ProdutoInvalidoException`      | **unchecked** | Dados inválidos ao criar um produto ou ao cadastrá-lo na loja          |
| `ProdutoNaoEncontradoException` | **unchecked** | Busca por um produto (ou jogo) que não existe na loja                  |
| `PersistenciaException`         | **unchecked** | Erro ao ler ou gravar os dados (por exemplo, uma `IOException` no CSV) |

### Enum `Categoria`

* Constantes: `RPG`, `FPS`, `CORRIDA`, `ESPORTE` e `ESTRATEGIA`.

### Classe abstrata `Produto`

#### Construtor:

* `Produto(String nome, String desenvolvedora, Categoria categoria, Double preco, Integer qtdVendida)`

Deve validar as seguintes condições:
- O nome não pode ser nulo, vazio ou em branco.
- A desenvolvedora não pode ser nula, vazia ou em branco.
- A categoria não pode ser nula.
- O preço não pode ser nulo nem negativo (jogos gratuitos, com preço `0.0`, são permitidos).
- A quantidade vendida não pode ser nula nem negativa.

Caso alguma dessas condições não seja atendida, deve ser lançada uma `ProdutoInvalidoException`.

#### Métodos:

* `calcularFaturamento()`
  * Retorna `preco * qtdVendida`.


* `calcularComissao()`
  * Método **abstrato**. Retorna a comissão da loja, ou seja, a parte do faturamento que fica com a loja
    (o restante é pago à desenvolvedora).


* `getTipo()`
  * Método **abstrato**. Retorna o tipo do produto como texto. É ele que será gravado no banco e no CSV.


* Deve conter apenas getters para todos os atributos.

### Classe `Jogo`

* `Jogo(String nome, String desenvolvedora, Categoria categoria, Double preco, Integer qtdVendida)`
* `calcularComissao()`: retorna **30%** do faturamento.
* `getTipo()`: retorna `"JOGO"`.

### Classe `Dlc`

* `Dlc(String nome, String desenvolvedora, Categoria categoria, Double preco, Integer qtdVendida, String jogoBase)`
  * Além das validações de `Produto`, o `jogoBase` (nome do jogo ao qual a DLC pertence) não pode ser nulo,
    vazio ou em branco. Caso seja, deve lançar `ProdutoInvalidoException`.
* `calcularComissao()`: retorna **15%** do faturamento.
* `getTipo()`: retorna `"DLC"`.
* Deve conter apenas getter para o `jogoBase`.

### Interface `ProdutoPersistencia` (pacote `school.sptech.persistencia`)

* `void salvar(Produto produto)`
* `List<Produto> listar()`

---

### Classe `ProdutoBanco` 🗄️ (pacote `school.sptech.persistencia`)

Implementa `ProdutoPersistencia` gravando os produtos no banco de dados `H2`.
A classe já possui o atributo `jdbcTemplate` e o construtor. **Utilize o `jdbcTemplate`** para acessar o banco.

Estrutura da tabela:

```sql
CREATE TABLE produto (
  id INT AUTO_INCREMENT PRIMARY KEY,
  tipo VARCHAR(10) NOT NULL, -- JOGO ou DLC
  nome VARCHAR(255) NOT NULL,
  desenvolvedora VARCHAR(255) NOT NULL,
  categoria VARCHAR(20) NOT NULL, -- nome da constante do enum (ex.: RPG)
  preco DECIMAL(10, 2) NOT NULL,
  qtd_vendida INT NOT NULL,
  jogo_base VARCHAR(255) -- preenchido apenas para DLC
)
```

* `salvar(Produto produto)`
  * Insere o produto na tabela. O `id` é gerado pelo banco.
  * O `tipo` deve ser o retorno de `getTipo()`.
  * A `categoria` deve ser gravada com o nome da constante (ex.: `"CORRIDA"`).
  * Para um `Jogo`, o `jogo_base` deve ficar **nulo**.


* `listar()`
  * Retorna todos os produtos da tabela, **na ordem do `id`**.
  * Cada linha deve virar um `Jogo` ou uma `Dlc`, de acordo com a coluna `tipo`.
  * Retorna uma lista vazia se a tabela estiver vazia.

> 💡 Como cada linha pode virar um `Jogo` **ou** uma `Dlc`, o `BeanPropertyRowMapper` não resolve. Monte cada
> objeto você mesmo, passando uma lambda `(rs, linha) -> { ... }` para o `query`. O `rs` (`ResultSet`) representa
> a linha atual, e você lê as colunas com `rs.getString("nome")`, `rs.getDouble("preco")`, `rs.getInt("qtd_vendida")`:
>
> ```java
> jdbcTemplate.query("SELECT * FROM produto ORDER BY id", (rs, linha) -> {
>     String tipo = rs.getString("tipo");
>     // leia as outras colunas e retorne um new Jogo(...) ou new Dlc(...)
> });
> ```
>
> 💡 Para converter o texto da coluna em enum, use `Categoria.valueOf("CORRIDA")`.

### Classe `ProdutoCsv` 📄 (pacote `school.sptech.persistencia`)

Implementa `ProdutoPersistencia` gravando os produtos em um arquivo CSV.
A classe já possui o atributo `caminhoArquivo` e o construtor.

Formato do arquivo (veja o exemplo em `produtos.csv`, na raiz do projeto):

```csv
tipo;nome;desenvolvedora;categoria;preco;qtdVendida;jogoBase
JOGO;Reino Perdido;Pixel Forge;RPG;199.90;1200;
DLC;Reino Perdido: Ilhas do Norte;Pixel Forge;RPG;49.90;800;Reino Perdido
```

- O separador é **ponto e vírgula** (`;`).
- A **primeira linha** é o cabeçalho e não representa um produto.
- O preço usa **ponto** como separador decimal e é gravado com **2 casas**.
- Para um `Jogo`, a coluna `jogoBase` fica **vazia** (a linha termina com `;`).

* `salvar(Produto produto)`
  * Acrescenta o produto em uma nova linha **no final** do arquivo.
  * Se o arquivo ainda não existir, deve escrever o cabeçalho antes. O cabeçalho **não** pode
    se repetir.
  * Se ocorrer um erro de escrita, deve lançar `PersistenciaException`.


* `listar()`
  * Lê o arquivo e retorna os produtos, na ordem em que aparecem.
  * Deve ignorar o cabeçalho e as linhas em branco.
  * Cada linha deve virar um `Jogo` ou uma `Dlc`, de acordo com a coluna `tipo`.
  * Se o arquivo **não existir**, retorna uma lista vazia.
  * Se ocorrer um erro de leitura, deve lançar `PersistenciaException`.

> 💡 Para saber se o arquivo já existe (e decidir se precisa escrever o cabeçalho), use `new File(caminho).exists()`.\
> 💡 Para gravar no final do arquivo sem apagar o conteúdo, use `new FileWriter(caminho, true)`. O `true` liga o modo *append*.\
> 💡 Ao gravar o preço, use `String.format(Locale.US, "%.2f", preco)` para garantir o **ponto** como separador.

---

### Classe `Loja` 🛒

#### Construtor:

* `Loja(String nome, ProdutoPersistencia persistencia)`
  * Inicializa os atributos `nome` e `persistencia`.

> ⚠️ A `Loja` **não guarda** uma lista de produtos: todos os métodos devem usar a `persistencia`
> (`salvar` e `listar`). A `Loja` também **não pode** saber se está usando banco ou CSV.

#### Métodos:

* `cadastrar(Produto produto)`
  * Salva o produto na persistência.
  * Se o produto for nulo, ou se já existir um produto com o **mesmo nome** (ignorando maiúsculas/minúsculas),
    deve lançar `ProdutoInvalidoException` e **não** salvar.


* `buscarPorNome(String nome)`
  * Retorna o produto com o nome informado (ignorando maiúsculas/minúsculas).
  * Se não existir, deve lançar `ProdutoNaoEncontradoException`.


* `getFaturamentoTotal()`
  * Retorna a soma do faturamento de todos os produtos. Se não houver produtos, retorna `0.0`.


* `getTotalComissoes()`
  * Retorna a soma da comissão de todos os produtos. Se não houver produtos, retorna `0.0`.


* `getProdutosPorCategoria(Categoria categoria)`
  * Retorna os produtos da categoria informada, na ordem em que estão na persistência.
  * Retorna uma lista vazia se nenhum produto corresponder.


* Deve conter apenas getters para todos os atributos.

---

### Desafios 🔥

#### `getDesenvolvedoraMaisRentavel()`

Retorna o **nome** da desenvolvedora que mais faturou na loja, somando o faturamento (`calcularFaturamento()`)
de **todos** os produtos dela, jogos e DLCs.

⚠️ Atenção: **não** é a desenvolvedora do produto que mais faturou! Uma desenvolvedora com vários produtos
pode faturar mais, no total, do que outra com um único grande sucesso. Veja o exemplo:

| Produto         | Tipo | Desenvolvedora | Faturamento |
|-----------------|------|----------------|------------:|
| Gol de Placa    | JOGO | Bola Games     |  374.750,00 |
| Turbo Mania     | JOGO | Velozes Studio |  269.700,00 |
| Pistas Noturnas | DLC  | Velozes Studio |   44.850,00 |
| Turbo Mania 2   | JOGO | Velozes Studio |   99.900,00 |

O produto que mais faturou é o *Gol de Placa*, da **Bola Games**. Mas, somando por desenvolvedora:

| Desenvolvedora | Faturamento total                                   |
|----------------|-----------------------------------------------------|
| Bola Games     | 374.750,00                                          |
| Velozes Studio | 269.700,00 + 44.850,00 + 99.900,00 = **414.450,00** |

➡️ O método deve retornar `"Velozes Studio"`.

Regras:
* Em caso de empate, retorna a desenvolvedora que aparece **primeiro** na listagem.
* Se não houver produtos, retorna `null`.

#### `getFaturamentoFranquia(String nomeJogo)`

Uma **franquia** é um jogo junto com todas as suas DLCs. Este método retorna o faturamento total da franquia:
o faturamento do **jogo** com o nome informado **mais** o faturamento de todas as **DLCs** cujo `jogoBase` é esse
jogo. A comparação de nomes deve ignorar maiúsculas/minúsculas.

Exemplo:

| Produto                       | Tipo | jogoBase      | Faturamento |
|-------------------------------|------|---------------|------------:|
| Reino Perdido                 | JOGO |               |  239.880,00 |
| Reino Perdido: Ilhas do Norte | DLC  | Reino Perdido |   39.920,00 |
| Reino Perdido: Trilha Sonora  | DLC  | Reino Perdido |    9.950,00 |
| Gol de Placa                  | JOGO |               |  374.750,00 |

| Chamada                                                   | Resultado                                                  |
|-----------------------------------------------------------|------------------------------------------------------------|
| `getFaturamentoFranquia("Reino Perdido")`                 | 239.880,00 + 39.920,00 + 9.950,00 = **289.750,00**         |
| `getFaturamentoFranquia("reino perdido")`                 | **289.750,00** (ignora maiúsculas/minúsculas)              |
| `getFaturamentoFranquia("Gol de Placa")`                  | **374.750,00** (jogo sem DLC: só o faturamento dele)       |
| `getFaturamentoFranquia("Reino Perdido: Ilhas do Norte")` | lança `ProdutoNaoEncontradoException` (é uma DLC, não um jogo) |
| `getFaturamentoFranquia("Jogo Inexistente")`              | lança `ProdutoNaoEncontradoException`                      |

Regras:
* Deve existir um **`Jogo`** com o nome informado. Caso contrário, deve lançar `ProdutoNaoEncontradoException`.
  Isso inclui o caso em que o nome informado é de uma **DLC**, e o caso em que existem DLCs daquele jogo, mas o
  jogo em si não está cadastrado.
* A ordem dos produtos não importa: uma DLC pode aparecer antes do seu jogo na listagem.
