package school.sptech;

public class Musculacao extends Plano {

    private final Boolean vinteQuatroHoras;

    public Musculacao(String nome, Double precoBase, Boolean vinteQuatroHoras) {
        super(nome, precoBase);
        this.vinteQuatroHoras = vinteQuatroHoras;
    }

    @Override
    public Double calcularMensalidade() {
        if (vinteQuatroHoras) {
            return getPrecoBase() * 1.2;
        }

        return getPrecoBase();
    }

    public Boolean getVinteQuatroHoras() {
        return vinteQuatroHoras;
    }
}
