package school.sptech.provider.biblioteca;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.BibliotecaFixture;
import school.sptech.provider.Cenarios;

public class BuscarDisponiveisProvider {

    // biblioteca, esperado
    public static class Disponiveis extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f = new BibliotecaFixture();

            Object up = ItemFactory.filme("Up: Altas Aventuras", 2009, 20.0, "Pete Docter", 96, 2, 1, 4);
            Object comCopia = BibliotecaFactory.build(List.of(
                  ItemFactory.livro("Duna", 1965, 100.0, "Frank Herbert", "FICCAO", true, 2), up));

            return Stream.of(
                  cenario("Acervo completo: deve retornar O Hobbit, Steve Jobs e Interestelar",
                        f.biblioteca, List.of(f.hobbit, f.steveJobs, f.interestelar)),
                  cenario("Livro Duna emprestado e filme Up com 1 das 2 cópias emprestada: deve retornar só o Up",
                        comCopia, List.of(up))
            );
        }
    }

    public static class IgnoraIndisponiveis extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object duna = ItemFactory.livro("Duna", 100.0, "FICCAO");
            Object misturado = BibliotecaFactory.build(List.of(
                  ItemFactory.revista("Superinteressante", 2021, 25.0, 450),
                  ItemFactory.filme("Avatar", 2009, 10.0, "James Cameron", 162, 1, 1, 4),
                  duna));

            Object it = ItemFactory.livro("It: A Coisa", 30.0, "TERROR");
            Object semCopia = BibliotecaFactory.build(List.of(
                  ItemFactory.filme("Titanic", 1997, 30.0, "James Cameron", 195, 2, 2, 9),
                  ItemFactory.revista("Veja", 2019, 20.0, 2601),
                  it));

            return Stream.of(
                  cenario("Revista, filme emprestado e o livro Duna disponível: deve retornar só Duna", misturado, List.of(duna)),
                  cenario("Filme com as 2 cópias emprestadas, revista e o livro It disponível: deve retornar só It", semCopia, List.of(it))
            );
        }
    }
}
