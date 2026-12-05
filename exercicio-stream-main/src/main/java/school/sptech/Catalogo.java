package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Jogo> jogos = new ArrayList<>();

    public void adicionarJogo(Jogo jogo) {
        this.jogos.add(jogo);
    }

    public Boolean existeJogoDoGenero(Genero genero) {
        if (this.jogos.isEmpty()) {
            return false;
        }

        List<Jogo> jogosDoGenero = this.jogos.stream()
                .filter(jogo -> jogo.getGeneros().contains(genero))
                .toList();

        return !jogosDoGenero.isEmpty();
    }

    public Boolean todosJogosSaoMaisCaroQue(Double precoDeCorte) {
        List<Jogo> jogosFiltrados = this.jogos.stream()
                .filter(jogo -> jogo.getPreco() > precoDeCorte)
                .toList();

        return jogosFiltrados.size() == this.jogos.size();
    }

    public List<Jogo> buscarJogosMaisBaratosQue(Double precoDeCorte) {
        List<Jogo> jogosFiltrados = this.jogos.stream()
                .filter(jogo -> jogo.getPreco() < precoDeCorte)
                .toList();

        return jogosFiltrados;
    }

    public List<Jogo> buscarJogoPorGenero(Genero genero) {
        List<Jogo> jogosFiltrados = this.jogos.stream()
                .filter(jogo -> jogo.getGeneros().contains(genero))
                .toList();
        return jogosFiltrados;
    }

    public List<Jogo> buscarJogoExclusivo() {
        List<Jogo> jogosFiltrados = this.jogos.stream()
                .filter(jogo -> jogo)
                .toList();

        return jogosFiltrados;
    }

    /*
    buscarJogoExclusivo()
    Retorna uma lista com os jogos exclusivos, na ordem em que foram adicionados.

    buscarJogoPorNome(String nome)
    Retorna o primeiro jogo cujo nome seja igual ao nome informado, ignorando maiúsculas e minúsculas.
    Se nenhum jogo for encontrado, o método deve retornar null.

    calcularPrecoTotalTodosJogos()
    Retorna a soma dos preços de todos os jogos do catálogo.
    Se o catálogo estiver vazio, retorna 0.0.

    calcularMediaPrecoTodosJogos()
    Retorna a média dos preços de todos os jogos do catálogo.
    Se o catálogo estiver vazio, retorna 0.0.

    ordenarJogosPorNome()
    Retorna uma nova lista com todos os jogos ordenados pelo nome, em ordem alfabética crescente, ignorando maiúsculas e minúsculas.
    A lista jogos do catálogo não deve ser alterada.

    buscarDlcPorNome(String nome)
    Retorna a primeira Dlc cujo nome seja igual ao nome informado, ignorando maiúsculas e minúsculas.
    Se nenhuma DLC for encontrada, o método deve retornar null.

    adicionarDlcNoJogo(String nomeJogo, String nomeDlc, Double precoDlc, String conteudo)
    Procura, entre os jogos que não são DLC, o primeiro jogo cujo nome seja igual a nomeJogo (ignorando maiúsculas e minúsculas).
    Se encontrar, cria uma nova Dlc e a adiciona ao final da lista jogos, com os seguintes dados:
    nome e preco: os valores nomeDlc e precoDlc recebidos.
    generos: uma cópia da lista de gêneros do jogo.
    plataformas: uma cópia da lista de plataformas do jogo.
    desenvolvedora: a mesma do jogo.
    conteudo: o valor recebido.
    Se nenhum jogo for encontrado, nada deve acontecer.

    adicionarPlataforma(Plataforma plataforma, List<String> nomeJogos)
    Adiciona a plataforma a todos os jogos cujo nome esteja presente na lista nomeJogos (ignorando maiúsculas e minúsculas).
    Dica: reaproveite o método adicionarPlataforma da classe Jogo.

    removerPlataforma(Plataforma plataforma, List<String> nomeJogos)
    Remove a plataforma de todos os jogos cujo nome esteja presente na lista nomeJogos (ignorando maiúsculas e minúsculas).
    Os jogos que não possuírem a plataforma não devem ser alterados.

    buscarJogoPorPlataforma(Plataforma plataforma)
    Retorna uma lista com os jogos que estão disponíveis na plataforma informada, na ordem em que foram adicionados.

    buscarJogoQueTemDlc() (Desafio 🔥)
    Retorna uma lista com os jogos (que não são DLC) que possuem pelo menos uma DLC.
    Como a Dlc não guarda uma referência ao jogo original, considere que uma Dlc pertence a um jogo quando ambos possuem a mesma desenvolvedora (ignorando maiúsculas e minúsculas) e a mesma lista de gêneros.
    A lista deve respeitar a ordem em que os jogos foram adicionados.

    top3EmpresasQueMaisTemJogos() (Desafio 🔥)
    Retorna o nome das três desenvolvedoras que possuem mais jogos no catálogo, da que possui mais jogos para a que possui menos.
    Em caso de empate na quantidade de jogos, desempate pela ordem alfabética do nome da desenvolvedora.
    Se houver menos de três desenvolvedoras, retorna apenas as existentes.
    Se o catálogo estiver vazio, retorna uma lista vazia.
     */

    public Jogo buscarJogoPorNome(String nome) {
        return null;
    }

    public Double calcularPrecoTotalTodosJogos() {
        return null;
    }

    public Double calcularMediaPrecoTodosJogos() {
        return null;
    }

    public List<Jogo> ordenarJogosPorNome() {
        return null;
    }

    public Dlc buscarDlcPorNome(String nome) {
        return null;
    }

    public void adicionarDlcNoJogo(String nomeJogo, String nomeDlc, Double precoDlc, String conteudo) {
        return;
    }

    public void adicionarPlataforma(Plataforma plataforma, List<String> nomeJogos) {
        return;
    }

    public void removerPlataforma(Plataforma plataforma, List<String> nomeJogos) {
        return;
    }

    public List<Jogo> buscarJogoPorPlataforma(Plataforma plataforma) {
        return null;
    }

    public List<Jogo> buscarJogoQueTemDlc() {
        return null;
    }

    public List<String> top3EmpresasQueMaisTemJogos() {
        return null;
    }

    public List<Jogo> getJogos() {
        return jogos;
    }
}
