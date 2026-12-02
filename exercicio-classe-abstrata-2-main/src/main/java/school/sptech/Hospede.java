package school.sptech;

import school.sptech.exceptions.ValorInvalidoException;

public abstract class Hospede {

    private String nome;
    private String documento;
    private Integer quarto;
    private Integer dias;
    private Double consumo;

    public Hospede(String nome, String documento, Integer quarto, Integer dias, Double consumo) {
        this.nome = nome;
        this.documento = documento;
        this.quarto = quarto;
        setDias(dias);
        setConsumo(consumo);
    }

    public abstract Double calcularDiaria();

    public abstract Integer calcularPontosFidelidade();

    public abstract String getTipo();

    public Double calcularTotalEstadia() {
        Double total = 0.0;

        for (int i = 0; i < dias; i++) {
            if (i > 6) {
                total += calcularDiaria() * 0.85;
            } else {
                total += calcularDiaria();
            }
        }

        if (consumo > 0) {
            total += (consumo * 0.1) + consumo;
        }

        return total;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Integer getQuarto() {
        return quarto;
    }

    public void setQuarto(Integer quarto) {
        this.quarto = quarto;
    }

    public Integer getDias() {
        return dias;
    }

    public void setDias(Integer dias) {
        if (dias == null || dias <= 0) {
            throw new ValorInvalidoException("Valor inválido!");
        }

        this.dias = dias;
    }

    public Double getConsumo() {
        return consumo;
    }

    public void setConsumo(Double consumo) {
        if (consumo == null || consumo < 0) {
            throw new ValorInvalidoException("Valor inválido!");
        }

        this.consumo = consumo;
    }
}
