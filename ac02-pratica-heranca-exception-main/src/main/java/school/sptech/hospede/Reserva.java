package school.sptech.hospede;

import school.sptech.exceptions.DadoInvalidoException;

public class Reserva {
    private Integer numeroQuarto;
    private Integer qtdDiarias;
    private Double valorDiaria;
    private Boolean ativa;

    public Reserva(Integer numeroQuarto, Integer qtdDiarias, Double valorDiaria) {
        if (numeroQuarto == null ||
                numeroQuarto <= 0 ||
                qtdDiarias == null ||
                qtdDiarias <= 0 ||
                valorDiaria == null ||
                valorDiaria <= 0) {
            throw new DadoInvalidoException();
        }

        this.numeroQuarto = numeroQuarto;
        this.qtdDiarias = qtdDiarias;
        this.valorDiaria = valorDiaria;
        this.ativa = true;
    }

    public Double calcularValor() {
        Double valor = valorDiaria * qtdDiarias;

        if (qtdDiarias > 5) {
            valor *= 0.8;
        }

        if (qtdDiarias <= 10) {
            valor += 40;
        }

        return valor;
    }

    public void finalizar() {
        this.ativa = false;
    }

    public Integer getNumeroQuarto() {
        return numeroQuarto;
    }

    public Integer getQtdDiarias() {
        return qtdDiarias;
    }

    public Double getValorDiaria() {
        return valorDiaria;
    }

    public Boolean getAtiva() {
        return ativa;
    }
}
