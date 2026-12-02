package school.sptech;

import school.sptech.exception.DadoInvalidoException;

public abstract class Item {

    private String titulo;
    private Integer ano;
    private Double precoBase;

    public Item(String titulo, Integer ano, Double precoBase) {
        if (titulo == null || titulo.isBlank()
                || ano < 1900
                || precoBase < 0) {
            throw new DadoInvalidoException();
        }

        this.titulo = titulo;
        this.ano = ano;
        this.precoBase = precoBase;
    }

    public abstract Double calcularPrecoFinal();

    public Double calcularValorReposicao() {
        if (ano < 1950) {
            return calcularPrecoFinal() * 5;
        }

        return calcularPrecoFinal() * 3;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAno() {
        return ano;
    }

    public Double getPrecoBase() {
        return precoBase;
    }
}
