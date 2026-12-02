package school.sptech;

public enum Genero {
    FANTASIA(0.0),
    ROMANCE(0.1),
    TERROR(0.0),
    FICCAO(0.05),
    BIOGRAFIA(0.2);

    private final Double percentualDesconto;

    Genero(Double percentualDesconto){
        this.percentualDesconto = percentualDesconto;
    }

    public Double getPercentualDesconto() {
        return percentualDesconto;
    }
}
