package school.sptech;

public class Revista extends Item {

    private Integer edicao;

    public Revista(String titulo, Integer ano, Double precoBase, Integer edicao) {
        super(titulo, ano, precoBase);
        this.edicao = edicao;
    }

    @Override
    public Double calcularPrecoFinal() {
        if (edicao % 100 == 0) {
            return getPrecoBase() * 1.2;

        }
        return getPrecoBase();
    }

    public Integer getEdicao() {
        return edicao;
    }
}
