package school.sptech;

public abstract class Estatistica implements Observador {

    private Integer qtdPublicacoesRecebidas;

    public Estatistica() {
        qtdPublicacoesRecebidas = 0;
    }

    public abstract Double getPercentual();

    @Override
    public void receberPublicacao(Noticia noticia) {
        qtdPublicacoesRecebidas++;
    }

    public Integer getQtdPublicacoesRecebidas() {
        return qtdPublicacoesRecebidas;
    }
}
