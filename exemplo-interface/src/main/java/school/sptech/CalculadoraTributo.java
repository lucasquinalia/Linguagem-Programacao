package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class CalculadoraTributo {
    private List<Tributavel> tributaveis;

    public CalculadoraTributo() {
        this.tributaveis = new ArrayList<>();
    }

    public void adicionarTributavel(Tributavel tributavel) {
        tributaveis.add(tributavel);
    }

    public Double calcularTributoFinal() {
        Double total = 0.0;

        for (Tributavel tributavel : tributaveis) {
            total += tributavel.calcularTributo();

            if (tributavel instanceof Produto produto) {
                System.out.printf(String.valueOf(produto));
            }
        }
        return total;
    }
}
