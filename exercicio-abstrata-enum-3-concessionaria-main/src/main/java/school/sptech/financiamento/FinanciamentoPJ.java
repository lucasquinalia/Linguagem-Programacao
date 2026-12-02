package school.sptech.financiamento;

import school.sptech.Empresa;
import school.sptech.Veiculo;

public class FinanciamentoPJ extends Financiamento {

    private Empresa empresa;

    public FinanciamentoPJ(Veiculo veiculo, Integer parcelas, Empresa empresa) {
        super(veiculo, parcelas);
        this.empresa = empresa;
    }

    @Override
    public Double calcularValorFinanciamento() {
        return this.getVeiculo().calcularValorFinal() * (1 + empresa.getTipo().getJuros());
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
}
