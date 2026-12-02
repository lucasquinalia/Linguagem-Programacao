package school.sptech;

public class Familia extends Hospede {

    private Integer qtdCriancas;

    public Familia(String nome, String documento, Integer quarto, Integer dias, Double consumo, Integer qtdCriancas) {
        super(nome, documento, quarto, dias, consumo);

        this.qtdCriancas = qtdCriancas;
    }

    @Override
    public Double calcularDiaria() {
        Double diaria = 1200.0;

        if (qtdCriancas == null || qtdCriancas < 0) {
            this.qtdCriancas = 0;
        }

        for (int i = 0; i < qtdCriancas; i++) {
            if (i > 1 && i < 4) {
                diaria += 150;
            }
        }

        return diaria;
    }

    @Override
    public Double calcularTotalEstadia() {
        Double total = super.calcularTotalEstadia();

        if (super.getDias() > 5) {
            total = total * 0.95;
        }

        return total;
    }

    @Override
    public Integer calcularPontosFidelidade() {
        Integer pontos = 0;

        Double valorGasto = calcularTotalEstadia();

        pontos = (int) (valorGasto / 200);

        if (qtdCriancas == null || qtdCriancas < 0) {
            this.qtdCriancas = 0;
        }

        if (qtdCriancas > 0) {
            pontos += qtdCriancas * 5;
        }

        return pontos;
    }

    @Override
    public String getTipo() {
        return "Familia";
    }

    public Integer getQtdCriancas() {
        return qtdCriancas;
    }

    public void setQtdCriancas(Integer qtdCriancas) {
        this.qtdCriancas = qtdCriancas;
    }


}
