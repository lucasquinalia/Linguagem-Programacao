package school.sptech.provider.filme;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.ItemFactory;
import school.sptech.provider.Cenarios;

public class CopiasProvider {

    static Object filme(Integer copias, Integer emprestadas, Integer total) throws ReflectiveOperationException {
        return ItemFactory.filme("Interestelar", 2014, 30.0, "Christopher Nolan", 169, copias, emprestadas, total);
    }

    // filme, cópias emprestadas esperadas, total de empréstimos esperado
    public static class Emprestar extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("2 cópias, nenhuma emprestada, 3 empréstimos: deve ficar com 1 cópia emprestada e 4 empréstimos", filme(2, 0, 3), 1, 4),
                  cenario("3 cópias, 2 emprestadas, 7 empréstimos: deve ficar com 3 cópias emprestadas e 8 empréstimos", filme(3, 2, 7), 3, 8),
                  cenario("1 cópia, nenhuma emprestada, 0 empréstimos: deve ficar com 1 cópia emprestada e 1 empréstimo", filme(1, 0, 0), 1, 1)
            );
        }
    }

    public static class SemCopia extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("1 cópia, já emprestada: deve continuar com 1 cópia emprestada e 5 empréstimos", filme(1, 1, 5), 1, 5),
                  cenario("2 cópias, as 2 emprestadas: deve continuar com 2 cópias emprestadas e 6 empréstimos", filme(2, 2, 6), 2, 6),
                  cenario("4 cópias, as 4 emprestadas: deve continuar com 4 cópias emprestadas e 9 empréstimos", filme(4, 4, 9), 4, 9)
            );
        }
    }

    // filme, estaEmprestado esperado
    public static class Disponivel extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("2 cópias, 1 emprestada: deve retornar false", filme(2, 1, 1), false),
                  cenario("3 cópias, nenhuma emprestada: deve retornar false", filme(3, 0, 0), false)
            );
        }
    }

    public static class Indisponivel extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("2 cópias, as 2 emprestadas: deve retornar true", filme(2, 2, 2), true),
                  cenario("1 cópia, emprestada: deve retornar true", filme(1, 1, 1), true),
                  cenario("5 cópias, as 5 emprestadas: deve retornar true", filme(5, 5, 9), true)
            );
        }
    }
}
