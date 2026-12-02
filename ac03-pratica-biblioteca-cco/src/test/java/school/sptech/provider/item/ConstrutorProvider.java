package school.sptech.provider.item;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.provider.Cenarios;

public class ConstrutorProvider {

    // titulo, ano, precoBase
    public static class Limites extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() {
            return Stream.of(
                  cenario("Ano 1900 e preço base 0.00: não deve lançar exception", "O Hobbit", 1900, 0.0),
                  cenario("Ano 2024 e preço base 59.90: não deve lançar exception", "Duna", 2024, 59.9),
                  cenario("Título curto (\"Up\"): não deve lançar exception", "Up", 2009, 10.0)
            );
        }
    }

    public static class TituloInvalido extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() {
            return Stream.of(
                  cenario("Título nulo", null, 2000, 10.0),
                  cenario("Título em branco (\"   \")", "   ", 2000, 10.0),
                  cenario("Título vazio (\"\")", "", 2000, 10.0)
            );
        }
    }

    public static class AnoInvalido extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() {
            return Stream.of(
                  cenario("Ano 1899 (antes de 1900)", "O Hobbit", 1899, 10.0),
                  cenario("Ano 1500", "O Hobbit", 1500, 10.0)
            );
        }
    }

    public static class PrecoBaseInvalido extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() {
            return Stream.of(
                  cenario("Preço base negativo (-0.01)", "O Hobbit", 2000, -0.01),
                  cenario("Preço base negativo (-50.00)", "O Hobbit", 2000, -50.0)
            );
        }
    }
}
