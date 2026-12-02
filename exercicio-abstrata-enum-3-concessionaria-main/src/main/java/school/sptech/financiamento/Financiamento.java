package school.sptech.financiamento;

import school.sptech.Veiculo;
import school.sptech.exceptions.PagamentoInvalidoException;

public abstract class Financiamento {
    private Veiculo veiculo;
    private Integer parcelas;
    private Integer parcelasPagas;

    public Financiamento(Veiculo veiculo, Integer parcelas) {
        this.veiculo = veiculo;
        this.parcelas = parcelas;
        this.parcelasPagas = 0;
    }

    public abstract Double calcularValorFinanciamento();

    public Double calcularValorParcela() {
        return calcularValorFinanciamento() / parcelas;
    }

    public void pagarParcela(Double valorPago) {
        if (valorPago == null || !valorPago.equals(calcularValorParcela())) {
            throw new PagamentoInvalidoException();
        }

        if (parcelasPagas.equals(parcelas)) {
            throw new PagamentoInvalidoException();
        }

        parcelasPagas++;
    }

    public Double calcularValorPago() {
        return parcelasPagas * calcularValorParcela();
    }

    public Double calcularValorAPagar() {
        return (parcelas - parcelasPagas) * calcularValorParcela();
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Integer getParcelas() {
        return parcelas;
    }

    public void setParcelas(Integer parcelas) {
        this.parcelas = parcelas;
    }

    public Integer getParcelasPagas() {
        return parcelasPagas;
    }

    public void setParcelasPagas(Integer parcelasPagas) {
        this.parcelasPagas = parcelasPagas;
    }
}
