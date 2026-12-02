package school.sptech;

public class JogoTabuleiro extends Produto {

    private Integer qtdPecas;

    public JogoTabuleiro(String nome, Raridade raridade, Integer qtdPecas) {
        super(nome, raridade);
        this.qtdPecas = qtdPecas;
    }

    @Override
    public Double calcularPreco() {
        Double valorFinal = 0.0;

        valorFinal += qtdPecas * 0.5;

        valorFinal += valorFinal * (this.getRaridade().getAdicionalPorcentagem() / 100);

        return valorFinal;
    }

    public Integer getQtdPecas() {
        return qtdPecas;
    }

    public void setQtdPecas(Integer qtdPecas) {
        this.qtdPecas = qtdPecas;
    }
}
