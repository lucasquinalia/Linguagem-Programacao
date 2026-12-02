package school.sptech.provider.livro;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.ItemFactory;
import school.sptech.provider.Cenarios;

public class CalcularPrecoFinalProvider {

    static Object livro(String titulo, Double preco, String genero, Integer emprestimos)
          throws ReflectiveOperationException {
        return ItemFactory.livro(titulo, 2000, preco, "Autor", genero, false, emprestimos);
    }

    // livro, esperado
    public static class DescontoGenero extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("BIOGRAFIA, preço base 60.00, 3 empréstimos: deve retornar 48.00", livro("Steve Jobs", 60.0, "BIOGRAFIA", 3), 48.0),
                  cenario("ROMANCE, preço base 40.00, 0 empréstimos: deve retornar 36.00", livro("Dom Casmurro", 40.0, "ROMANCE", 0), 36.0),
                  cenario("FANTASIA (sem desconto), preço base 50.00, 2 empréstimos: deve retornar 50.00", livro("O Hobbit", 50.0, "FANTASIA", 2), 50.0)
            );
        }
    }

    public static class Popular extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("FICCAO, preço base 100.00, 11 empréstimos: 95.00 + 10% = 104.50", livro("Duna", 100.0, "FICCAO", 11), 104.5),
                  cenario("FANTASIA, preço base 50.00, 20 empréstimos: 50.00 + 10% = 55.00", livro("O Hobbit", 50.0, "FANTASIA", 20), 55.0)
            );
        }
    }

    public static class LimitePopular extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("BIOGRAFIA, preço base 60.00, exatamente 10 empréstimos: deve retornar 48.00", livro("Steve Jobs", 60.0, "BIOGRAFIA", 10), 48.0),
                  cenario("FANTASIA, preço base 50.00, exatamente 10 empréstimos: deve retornar 50.00", livro("O Hobbit", 50.0, "FANTASIA", 10), 50.0)
            );
        }
    }
}
