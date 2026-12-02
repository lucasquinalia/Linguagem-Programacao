package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Jornal {

    private final String nome;
    private List<Observador> observadores;

    public Jornal(String nome) {
        this.nome = nome;
        this.observadores = new ArrayList<>();
    }

    public void inscrever(Observador observador) {
        observadores.add(observador);
    }

    public void desinscrever(Observador observador) {
        for (int i = 0; i < observadores.size(); i++) {
            if (observadores.get(i).equals(observador)) {
                observadores.remove(i);
                break;
            }
        }
    }

    public void publicar(Noticia noticia) {
        for (Observador observador : observadores) {
            observador.receberPublicacao(noticia);
        }
    }

    public Estatistica getMaiorPercentual() {
        Integer maior = null;

        for (int i = 0; i < observadores.size(); i++) {
            if (observadores.get(i) instanceof Estatistica) {
                Estatistica estatistica = (Estatistica) observadores.get(i);

                if (maior == null) {
                    maior = i;
                } else {
                    if (estatistica.getPercentual() > ((Estatistica) observadores.get(maior)).getPercentual()) {
                        maior = i;
                    }
                }
            }
        }

        if (maior == null) {
            return null;
        }

        return (Estatistica) observadores.get(maior);
    }

    public List<Leitor> getLeitoresPorTema(Tema tema) {
        List<Leitor> leitores = new ArrayList<>();

        for (Observador observador : observadores) {
            if (observador instanceof Leitor) {
                Leitor leitor = (Leitor) observador;

                if (leitor.getTemaFavorito().equals(tema)) {
                    leitores.add(leitor);
                }
            }
        }

        return leitores;
    }

    public String getJornalistaComMaisPublicacoes() {
        Integer maior = null;

        for (int i = 0; i < observadores.size(); i++) {
            if (observadores.get(i) instanceof EstatisticaJornalista) {
                EstatisticaJornalista estatistica = (EstatisticaJornalista) observadores.get(i);

                if (maior == null) {
                    maior = i;
                } else {
                    if (estatistica.getQtdPublicacoesJornalista() > ((EstatisticaJornalista) observadores.get(maior)).getQtdPublicacoesJornalista()) {
                        maior = i;
                    }
                }
            }
        }

        if (maior == null) {
            return null;
        }

        return ((EstatisticaJornalista) observadores.get(maior)).getJornalista();
    }

    public Tema getTemaFavorito() {
        Integer contagemPolitica = 0;
        Integer contagemTecnologia = 0;
        Integer contagemEntretenimento = 0;
        Integer contagemEsporte = 0;

        for (Observador observador : observadores) {
            if (observador instanceof Leitor) {
                Leitor leitor = (Leitor) observador;

                if (leitor.getTemaFavorito().equals(Tema.POLITICA)) {
                    contagemPolitica++;
                } else if (leitor.getTemaFavorito().equals(Tema.TECNOLOGIA)) {
                    contagemTecnologia++;
                } else if (leitor.getTemaFavorito().equals(Tema.ENTRETENIMENTO)) {
                    contagemEntretenimento++;
                } else {
                    contagemEsporte++;
                }
            }
        }

        if (contagemPolitica + contagemTecnologia + contagemEntretenimento + contagemEsporte == 0) {
            return null;
        }

        List<Integer> contagens = new ArrayList<>();

        contagens.add(contagemPolitica);
        contagens.add(contagemTecnologia);
        contagens.add(contagemEntretenimento);
        contagens.add(contagemEsporte);

        Integer maior = 0;

        for (int i = 1; i < contagens.size(); i++) {
            if (contagens.get(i) > contagens.get(maior)) {
                maior = i;
            }
        }

        Tema[] temas = Tema.values();

        return temas[maior];
    }

    public Noticia getNoticiaMaisFavoritada() {
        List<Noticia> noticias = new ArrayList<>();
        List<Integer> qtdFavoritos = new ArrayList<>();

        for (Observador observador : observadores) {
            if (observador instanceof Leitor) {
                Leitor leitor = (Leitor) observador;

                for (Noticia noticia : leitor.getPublicacoesFavoritas()) {
                    if (!noticias.contains(noticia)) {
                        noticias.add(noticia);
                        qtdFavoritos.add(1);
                    } else {
                        Integer indiceNoticia = noticias.indexOf(noticia);

                        qtdFavoritos.set(indiceNoticia, qtdFavoritos.get(indiceNoticia) + 1);
                    }
                }
            }
        }

        if (noticias.isEmpty()) {
            return null;
        }

        Integer maior = 0;

        for (int i = 1; i < qtdFavoritos.size(); i++) {
            if (qtdFavoritos.get(i) > qtdFavoritos.get(maior)) {
                maior = i;
            }
        }

        return noticias.get(maior);
    }

    public String getNome() {
        return nome;
    }

    public List<Observador> getObservadores() {
        return observadores;
    }
}
