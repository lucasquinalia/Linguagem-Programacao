package school.sptech.provider.livro;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.ItemFactory;
import school.sptech.provider.Cenarios;

public class EmprestarDevolverProvider {

    // livro, emprestado esperado, total de empréstimos esperado
    public static class Emprestar extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(cenario("Livro disponível com 3 empréstimos: deve ficar emprestado com 4 empréstimos",
                  ItemFactory.livro("O Hobbit", 1937, 50.0, "J.R.R. Tolkien", "FANTASIA", false, 3), true, 4),
                  cenario("Livro disponível nunca emprestado: deve ficar emprestado com 1 empréstimo",
                        ItemFactory.livro("Duna", 1965, 100.0, "Frank Herbert", "FICCAO", false, 0), true, 1));
        }
    }

    public static class JaEmprestado extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(cenario("Livro já emprestado com 1 empréstimo: deve continuar emprestado com 1 empréstimo",
                  ItemFactory.livro("Dom Casmurro", 1900, 40.0, "Machado de Assis", "ROMANCE", true, 1), true, 1),
                  cenario("Livro já emprestado com 8 empréstimos: deve continuar emprestado com 8 empréstimos",
                        ItemFactory.livro("Duna", 1965, 100.0, "Frank Herbert", "FICCAO", true, 8), true, 8));
        }
    }
}
