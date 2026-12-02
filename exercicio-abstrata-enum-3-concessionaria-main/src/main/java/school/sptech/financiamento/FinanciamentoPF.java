package school.sptech.financiamento;

import school.sptech.Pessoa;
import school.sptech.Veiculo;

public class FinanciamentoPF extends Financiamento {
    private Pessoa pessoa;

    public FinanciamentoPF(Veiculo veiculo, Integer parcelas, Pessoa pessoa) {
        super(veiculo, parcelas);
        this.pessoa = pessoa;
    }

    @Override
    public Double calcularValorFinanciamento() {
        return this.getVeiculo().calcularValorFinal() * 1.2;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }
}
