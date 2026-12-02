package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Validador {

    private List<Validavel> validaveis = new ArrayList<>();

    public void adicionarValidavel(Validavel validavel) {
        validaveis.add(validavel);
    }

    public void validarTodos() {
        for (Validavel validavel : validaveis) {
            validavel.validar();
        }
    }
}
