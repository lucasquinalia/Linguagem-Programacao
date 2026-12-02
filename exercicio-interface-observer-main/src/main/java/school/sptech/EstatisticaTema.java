package school.sptech;

public class EstatisticaTema extends Estatistica {

    private final Tema tema;
    private Integer qtdPublicacoesTema;

    public EstatisticaTema(Tema tema) {
        this.tema = tema;
        this.qtdPublicacoesTema = 0;
    }

    @Override
    public void receberPublicacao(Noticia noticia) {
        super.receberPublicacao(noticia);

        if (noticia.getTema().equals(tema)) {
            qtdPublicacoesTema++;
        }
    }

    @Override
    public Double getPercentual() {
        if (super.getQtdPublicacoesRecebidas() == 0) {
            return 0.0;
        }

        return (qtdPublicacoesTema * 100.0) / super.getQtdPublicacoesRecebidas();
    }

    public Tema getTema() {
        return tema;
    }

    public Integer getQtdPublicacoesTema() {
        return qtdPublicacoesTema;
    }
}
