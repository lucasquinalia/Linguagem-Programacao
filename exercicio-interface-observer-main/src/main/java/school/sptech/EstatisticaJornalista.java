package school.sptech;

public class EstatisticaJornalista extends Estatistica {

    private final String jornalista;
    private Integer qtdPublicacoesJornalista;

    public EstatisticaJornalista(String jornalista) {
        this.jornalista = jornalista;
        this.qtdPublicacoesJornalista = 0;
    }

    @Override
    public void receberPublicacao(Noticia noticia) {
        super.receberPublicacao(noticia);

        if (noticia.getAutor().equals(jornalista)) {
            qtdPublicacoesJornalista++;
        }
    }

    @Override
    public Double getPercentual() {
        if (super.getQtdPublicacoesRecebidas() == 0) {
            return 0.0;
        }

        return (qtdPublicacoesJornalista * 100.0) / super.getQtdPublicacoesRecebidas();
    }

    public String getJornalista() {
        return jornalista;
    }

    public Integer getQtdPublicacoesJornalista() {
        return qtdPublicacoesJornalista;
    }
}
