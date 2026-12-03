package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Jogo> jogos = new ArrayList<>();

    public void adicionarJogo(Jogo jogo) {
        return;
    }

    public Boolean existeJogoDoGenero(Genero genero) {
        return null;
    }

    public Boolean todosJogosSaoMaisCaroQue(Double precoDeCorte) {
        return null;
    }

    public List<Jogo> buscarJogosMaisBaratosQue(Double precoDeCorte) {
        return null;
    }

    public List<Jogo> buscarJogoPorGenero(Genero genero) {
        return null;
    }

    public List<Jogo> buscarJogoExclusivo() {
        return null;
    }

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
