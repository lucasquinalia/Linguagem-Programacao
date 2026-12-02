package school.sptech.provider.biblioteca;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.BibliotecaFixture;
import school.sptech.provider.Cenarios;

public class AdicionarItemProvider {

    // biblioteca, item, lista esperada
    public static class Adiciona extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object duna = ItemFactory.livro("Duna", 100.0, "FICCAO");

            BibliotecaFixture f = new BibliotecaFixture();
            Object matrix = ItemFactory.filme("Matrix", 50.0, 136);
            List<Object> comMatrix = new java.util.ArrayList<>(f.itens());
            comMatrix.add(matrix);

            return Stream.of(
                  cenario("Biblioteca vazia: deve ficar só com o livro Duna", BibliotecaFactory.build(List.of()), duna, List.of(duna)),
                  cenario("Biblioteca com 6 itens: deve adicionar o filme Matrix no final", f.biblioteca, matrix, comMatrix)
            );
        }
    }

    public static class TituloRepetido extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f1 = new BibliotecaFixture();
            BibliotecaFixture f2 = new BibliotecaFixture();
            return Stream.of(
                  cenario("Revista \"o hobbit\" com O Hobbit já cadastrado: a lista deve continuar com os 6 itens",
                        f1.biblioteca, ItemFactory.revista("o hobbit", 2020, 10.0, 1), f1.itens()),
                  cenario("Livro \"INTERESTELAR\" com o filme Interestelar já cadastrado: a lista deve continuar com os 6 itens",
                        f2.biblioteca, ItemFactory.livro("INTERESTELAR", 30.0, "FICCAO"), f2.itens())
            );
        }
    }
}
