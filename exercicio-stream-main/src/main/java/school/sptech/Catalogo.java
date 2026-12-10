package school.sptech;

import java.util.ArrayList;
import java.util.Comparator;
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
                .filter(Jogo::ehExclusivo)
                .toList();

        return jogosFiltrados;
    }

    public Jogo buscarJogoPorNome(String nome) {
        Jogo jogoEncontrado = jogos.stream()
                .filter(jogo -> jogo.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);

        return jogoEncontrado;
    }

    public Double calcularPrecoTotalTodosJogos() {
        Double precoTotal = jogos.stream()
                .mapToDouble(Jogo::getPreco)
                .sum();

        return precoTotal;
    }

    public Double calcularMediaPrecoTodosJogos() {
        Double mediaPreco = jogos.stream()
                .mapToDouble(Jogo::getPreco)
                .average()
                .orElse(0.0);

        return mediaPreco;
    }

    public List<Jogo> ordenarJogosPorNome() {
        List<Jogo> jogosOrdenados = this.jogos.stream()
                .sorted((jogoA, jogoB) -> jogoA.getNome().compareToIgnoreCase(jogoB.getNome()))
                .toList();

        return jogosOrdenados;
    }

    public Dlc buscarDlcPorNome(String nome) {
        Dlc dlcEncontrada = (Dlc) jogos.stream()
                .filter(jogo -> jogo instanceof Dlc)
                .filter(jogo -> jogo.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);

        return dlcEncontrada;
    }

    public void adicionarDlcNoJogo(String nomeJogo, String nomeDlc, Double precoDlc, String conteudo) {
        List<Jogo> jogosNaoDlc = jogos.stream()
                .filter(jogo -> !(jogo instanceof Dlc))
                .toList();

        Jogo jogoEncontrado = jogosNaoDlc.stream()
                .filter(jogo -> jogo.getNome().equalsIgnoreCase(nomeJogo))
                .findFirst()
                .orElse(null);

        if (jogoEncontrado != null) {
            Dlc novaDlc = new Dlc(nomeDlc, precoDlc, new ArrayList<>(jogoEncontrado.getGeneros()), new ArrayList<>(jogoEncontrado.getPlataformas()), jogoEncontrado.getDesenvolvedora(), conteudo);
            jogos.add(novaDlc);
        }
    }

    public void adicionarPlataforma(Plataforma plataforma, List<String> nomeJogos) {
        List<String> nomeJogosLowerCase = nomeJogos.stream()
                .map(String::toLowerCase)
                .toList();

        jogos.stream()
                .filter(jogo -> nomeJogosLowerCase.contains(jogo.getNome().toLowerCase()))
                .forEach(jogo -> jogo.adicionarPlataforma(plataforma));
    }

    public void removerPlataforma(Plataforma plataforma, List<String> nomeJogos) {
        List<String> nomeJogosLowerCase = nomeJogos.stream()
                .map(String::toLowerCase)
                .toList();

        jogos.stream()
                .filter(jogo -> nomeJogosLowerCase.contains(jogo.getNome().toLowerCase()))
                .forEach(jogo -> jogo.getPlataformas().removeIf(
                        plataformaJogo -> plataformaJogo.getNome().equalsIgnoreCase(plataforma.getNome())
                        && plataformaJogo.getEmpresa().equalsIgnoreCase(plataforma.getEmpresa())
                ));
    }

    public List<Jogo> buscarJogoPorPlataforma(Plataforma plataforma) {
        List<Jogo> jogosFiltrados = jogos.stream()
                .filter(jogo -> jogo.getPlataformas().stream()
                        .anyMatch(plataformaJogo -> plataformaJogo.getNome().equalsIgnoreCase(plataforma.getNome())
                        && plataformaJogo.getEmpresa().equalsIgnoreCase(plataforma.getEmpresa())))
                .toList();

        return jogosFiltrados;
    }

    public List<Jogo> buscarJogoQueTemDlc() {
        List<Jogo> dlcs = jogos.stream()
                .filter(jogo -> jogo instanceof Dlc)
                .toList();

        List<Jogo> jogosFiltrados = jogos.stream()
                .filter(jogo -> !(jogo instanceof Dlc))
                .filter(jogo -> dlcs.stream()
                        .anyMatch(dlc -> dlc.getDesenvolvedora().equalsIgnoreCase(jogo.getDesenvolvedora())
                                && dlc.getGeneros().equals(jogo.getGeneros())))
                .toList();

        return jogosFiltrados;
    }

    public List<String> top3EmpresasQueMaisTemJogos() {
        List<Desenvolvedora> desenvolvedoras = new ArrayList<>();

        if (jogos.isEmpty()) {
            return Desenvolvedora.converterParaString(desenvolvedoras);
        }

        jogos.stream()
                .forEach(jogo -> {
                    List<String> listaConvertida = Desenvolvedora.converterParaString(desenvolvedoras);
                    if (!listaConvertida.contains(jogo.getDesenvolvedora())) {
                        Desenvolvedora desenvolvedora = new Desenvolvedora(jogo.getDesenvolvedora());
                        desenvolvedoras.add(desenvolvedora);
                    } else {
                        Integer index = listaConvertida.indexOf(jogo.getDesenvolvedora());
                        Desenvolvedora desenvolvedora = desenvolvedoras.get(index);
                        Integer quantidadeAtual = desenvolvedora.getQuantidade();
                        desenvolvedora.setQuantidade(quantidadeAtual + 1);
                    }
                });

        List<Desenvolvedora> desenvolvedorasOrdenadas = desenvolvedoras.stream()
                .sorted(Comparator.comparing(Desenvolvedora::getQuantidade))
                .toList();

        System.out.println(desenvolvedorasOrdenadas);

        List<String> top3 = Desenvolvedora.converterParaString(desenvolvedorasOrdenadas).stream()
                .limit(3)
                .toList();

        return top3;
    }

    public List<Jogo> getJogos() {
        return jogos;
    }
}
