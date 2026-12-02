package school.sptech.provider.revista;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.ItemFactory;
import school.sptech.provider.Cenarios;

public class CalcularPrecoFinalProvider {

    // revista, esperado
    public static class Comum extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("Edição 2601, preço base 30.00: deve retornar 30.00", ItemFactory.revista("Veja", 2019, 30.0, 2601), 30.0),
                  cenario("Edição 250 (não é múltipla de 100), preço base 20.00: deve retornar 20.00", ItemFactory.revista("Mundo Estranho", 2021, 20.0, 250), 20.0)
            );
        }
    }

    public static class Comemorativa extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("Edição 100, preço base 30.00: deve retornar 36.00", ItemFactory.revista("Superinteressante", 2019, 30.0, 100), 36.0),
                  cenario("Edição 500, preço base 50.00: deve retornar 60.00", ItemFactory.revista("Quatro Rodas", 2022, 50.0, 500), 60.0),
                  cenario("Edição 2600, preço base 25.00: deve retornar 30.00", ItemFactory.revista("Veja", 2019, 25.0, 2600), 30.0)
            );
        }
    }
}
