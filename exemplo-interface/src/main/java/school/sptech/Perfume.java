package school.sptech;

public class Perfume extends Produto {

    private String fragancia;

    public Perfume(String nome, Double preco, String fragancia) {
        super(nome, preco);
        this.fragancia = fragancia;
    }

    @Override
    public Double calcularTributo() {
        return super.getPreco() * 0.1;
    }
}
