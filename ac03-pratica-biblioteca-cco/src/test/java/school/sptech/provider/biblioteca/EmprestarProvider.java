package school.sptech.provider.biblioteca;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.BibliotecaFixture;
import school.sptech.provider.Cenarios;

public class EmprestarProvider {

    static Object hobbit() throws ReflectiveOperationException {
        return ItemFactory.livro("O Hobbit", 1937, 50.0, "J.R.R. Tolkien", "FANTASIA", false, 3);
    }

    // biblioteca, título, nome do usuário, usuário, empréstimos esperados do usuário, item, total esperado
    public static class Empresta extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f1 = new BibliotecaFixture();
            BibliotecaFixture f2 = new BibliotecaFixture();

            Object up = ItemFactory.filme("Up: Altas Aventuras", 2009, 20.0, "Pete Docter", 96, 2, 1, 6);
            Object eva = UsuarioFactory.build("Eva");
            Object bibliotecaUp = BibliotecaFactory.build("Biblioteca SPTech", List.of(up), List.of(eva));

            Object coraline = ItemFactory.livro("Coraline", 2002, 99.99, "Neil Gaiman", "FANTASIA", false, 2);
            Object it = ItemFactory.livro("It: A Coisa", 2000, 20.0, "Stephen King", "TERROR", false, 0);
            Object hugo = UsuarioFactory.build("Hugo", List.of(coraline));
            Object bibliotecaHugo = BibliotecaFactory.build("Biblioteca SPTech", List.of(it), List.of(hugo));

            return Stream.of(
                  cenario("Carla pega o livro O Hobbit (3 empréstimos)",
                        f1.biblioteca, "O Hobbit", "Carla", f1.carla, List.of(f1.hobbit), f1.hobbit, 4),
                  cenario("\"CARLA\" pega o filme \"interestelar\" (2 cópias, nenhuma emprestada)",
                        f2.biblioteca, "interestelar", "CARLA", f2.carla, List.of(f2.interestelar), f2.interestelar, 4),
                  cenario("Eva pega o filme Up: Altas Aventuras (2 cópias, 1 emprestada para outra pessoa)",
                        bibliotecaUp, "Up: Altas Aventuras", "Eva", eva, List.of(up), up, 7),
                  cenario("Hugo, já com Coraline (reposição 299.97, abaixo do limite), pega It: A Coisa: deve emprestar",
                        bibliotecaHugo, "It: A Coisa", "Hugo", hugo, List.of(coraline, it), it, 1)
            );
        }
    }

    public static class UsuarioInexistente extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f1 = new BibliotecaFixture();
            BibliotecaFixture f2 = new BibliotecaFixture();
            return Stream.of(
                  cenario("\"Zé\" pega O Hobbit: O Hobbit não deve ser emprestado",
                        f1.biblioteca, "O Hobbit", "Zé", f1.carla, List.of(), f1.hobbit, 3),
                  cenario("\"Carl\" (parecido com Carla) pega Interestelar: Interestelar não deve ser emprestado",
                        f2.biblioteca, "Interestelar", "Carl", f2.carla, List.of(), f2.interestelar, 3)
            );
        }
    }

    public static class ItemInexistente extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f1 = new BibliotecaFixture();
            BibliotecaFixture f2 = new BibliotecaFixture();
            return Stream.of(
                  cenario("Carla pega \"Harry Potter\": a Carla deve continuar sem empréstimos",
                        f1.biblioteca, "Harry Potter", "Carla", f1.carla, List.of(), null, null),
                  cenario("Carla pega \"Hobbit\" (parte do título O Hobbit): a Carla deve continuar sem empréstimos",
                        f2.biblioteca, "Hobbit", "Carla", f2.carla, List.of(), f2.hobbit, 3)
            );
        }
    }

    public static class NaoEmprestavel extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f = new BibliotecaFixture();
            Object eva = UsuarioFactory.build("Eva");
            Object veja = BibliotecaFactory.build("Biblioteca SPTech", List.of(ItemFactory.revista("Veja", 2019, 20.0, 2601)),
                  List.of(eva));
            return Stream.of(
                  cenario("Carla pega a Revista Galileu: a Carla deve continuar sem empréstimos",
                        f.biblioteca, "Revista Galileu", "Carla", f.carla, List.of(), null, null),
                  cenario("Eva pega a revista \"veja\": a Eva deve continuar sem empréstimos",
                        veja, "veja", "Eva", eva, List.of(), null, null)
            );
        }
    }

    public static class LimiteAtingido extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object it = ItemFactory.livro("It: A Coisa", 2000, 20.0, "Stephen King", "TERROR", false, 0);
            List<Object> doIvo = List.of(ItemFactory.livro("Carrie", 2000, 100.0, "Stephen King", "TERROR", false, 0));
            Object ivo = UsuarioFactory.build("Ivo", doIvo);

            Object jobs = ItemFactory.livro("Steve Jobs", 2011, 60.0, "Walter Isaacson", "BIOGRAFIA", false, 0);
            List<Object> daEva = List.of(
                  ItemFactory.livro("Dom Casmurro", 1900, 40.0, "Machado de Assis", "ROMANCE", false, 1),
                  ItemFactory.filme("Matrix", 1999, 50.0, "Wachowski", 136, 1, 1, 4));
            Object eva = UsuarioFactory.build("Eva", daEva);

            Object up = ItemFactory.filme("Up: Altas Aventuras", 2009, 20.0, "Pete Docter", 96, 2, 0, 2);
            List<Object> doGil = List.of(
                  ItemFactory.livro("O Hobbit", 1937, 50.0, "J.R.R. Tolkien", "FANTASIA", false, 3),
                  ItemFactory.filme("Toy Story", 1995, 20.0, "John Lasseter", 81, 1, 1, 5));
            Object gil = UsuarioFactory.build("Gil", doGil);

            return Stream.of(
                  cenario("Ivo, já com Carrie (reposição exatamente 300.00), pega It: A Coisa",
                        BibliotecaFactory.build("Biblioteca SPTech", List.of(it), List.of(ivo)), "It: A Coisa", "Ivo", ivo, doIvo, it, 0),
                  cenario("Eva, já com Dom Casmurro (livro de 1900, reposição 180.00) e Matrix (reposição 165.00), pega \"steve jobs\"",
                        BibliotecaFactory.build("Biblioteca SPTech", List.of(jobs), List.of(eva)), "steve jobs", "Eva", eva, daEva, jobs, 0),
                  cenario("Gil, já com O Hobbit (livro de 1937, reposição 250.00) e Toy Story (reposição 60.00), pega Up: Altas Aventuras",
                        BibliotecaFactory.build("Biblioteca SPTech", List.of(up), List.of(gil)), "Up: Altas Aventuras", "Gil", gil, doGil, up, 2)
            );
        }
    }

    public static class Indisponivel extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f1 = new BibliotecaFixture();
            BibliotecaFixture f2 = new BibliotecaFixture();
            return Stream.of(
                  cenario("Carla pega o livro Dom Casmurro, que está com a Ana",
                        f1.biblioteca, "Dom Casmurro", "Carla", f1.carla, List.of(), f1.domCasmurro, 1),
                  cenario("Carla pega o filme Toy Story, que tem 1 cópia e ela está com o Bruno",
                        f2.biblioteca, "Toy Story", "Carla", f2.carla, List.of(), f2.toyStory, 5)
            );
        }
    }
}
