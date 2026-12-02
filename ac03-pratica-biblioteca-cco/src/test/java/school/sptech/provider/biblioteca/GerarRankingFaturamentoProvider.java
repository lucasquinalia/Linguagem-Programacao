package school.sptech.provider.biblioteca;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.BibliotecaFixture;
import school.sptech.provider.Cenarios;

public class GerarRankingFaturamentoProvider {

    // biblioteca, esperado
    public static class Ordena extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f = new BibliotecaFixture();

            Object barato = ItemFactory.livro("Barato", 2000, 10.0, "Autor", "TERROR", false, 2);
            Object medio = ItemFactory.filme("Médio", 2000, 30.0, "Diretor", 80, 1, 0, 2);
            Object caro = ItemFactory.livro("Caro", 2000, 90.0, "Autor", "TERROR", false, 1);

            return Stream.of(
                  cenario("Acervo completo: O Hobbit (3 × 50.00 = 150.00), Toy Story (5 × 20.00 = 100.00), "
                              + "Interestelar (3 × 33.00 = 99.00), Dom Casmurro (1 × 36.00 = 36.00), Steve Jobs (0 × 48.00 = 0.00)",
                        f.biblioteca, List.of(f.hobbit, f.toyStory, f.interestelar, f.domCasmurro, f.steveJobs)),
                  cenario("Barato (2 × 10.00 = 20.00), Médio (2 × 30.00 = 60.00) e Caro (1 × 90.00 = 90.00): deve inverter a ordem",
                        BibliotecaFactory.build(List.of(barato, medio, caro)), List.of(caro, medio, barato))
            );
        }
    }

    public static class PrecoFinal extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object biografia = ItemFactory.livro("Biografia", 2000, 100.0, "Autor", "BIOGRAFIA", false, 1);
            Object filme = ItemFactory.filme("Filme Longo", 2000, 75.0, "Diretor", 130, 1, 0, 1);

            Object popular = ItemFactory.livro("Popular", 2000, 50.0, "Autor", "FANTASIA", false, 11);
            Object curto = ItemFactory.filme("Curto", 2000, 50.0, "Diretor", 85, 1, 0, 12);

            return Stream.of(
                  cenario("Livro BIOGRAFIA (base 100.00, final 80.00) e filme de 130 min (base 75.00, final 82.50), "
                              + "1 empréstimo cada: deve retornar Filme Longo, Biografia",
                        BibliotecaFactory.build(List.of(biografia, filme)), List.of(filme, biografia)),
                  cenario("Livro popular (11 × 55.00 = 605.00, pelo preço base seria 550.00) e filme (12 × 50.00 = 600.00): "
                              + "deve retornar Popular, Curto",
                        BibliotecaFactory.build(List.of(curto, popular)), List.of(popular, curto))
            );
        }
    }

    public static class Empate extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object zorro = ItemFactory.livro("Zorro", 2000, 25.0, "Autor", "FANTASIA", false, 4);
            Object avatar = ItemFactory.filme("Avatar", 2009, 50.0, "James Cameron", 80, 1, 0, 2);
            Object matilda = ItemFactory.livro("Matilda", 1988, 20.0, "Roald Dahl", "FANTASIA", false, 5);

            Object caju = ItemFactory.livro("Caju", 2000, 10.0, "Autor", "FANTASIA", false, 3);
            Object banana = ItemFactory.filme("Banana", 2000, 15.0, "Diretor", 80, 1, 0, 2);

            return Stream.of(
                  cenario("Zorro (4 × 25.00), Avatar (2 × 50.00) e Matilda (5 × 20.00), todos com 100.00: "
                              + "deve retornar Avatar, Matilda, Zorro",
                        BibliotecaFactory.build(List.of(zorro, avatar, matilda)), List.of(avatar, matilda, zorro)),
                  cenario("Caju (3 × 10.00) e Banana (2 × 15.00), ambos com 30.00: deve retornar Banana, Caju",
                        BibliotecaFactory.build(List.of(caju, banana)), List.of(banana, caju))
            );
        }
    }

    public static class EmpateIgnorandoCaixa extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object zorro = ItemFactory.livro("Zorro", 2000, 25.0, "Autor", "FANTASIA", false, 4);
            Object avatar = ItemFactory.filme("avatar", 2009, 50.0, "James Cameron", 80, 1, 0, 2);
            Object matilda = ItemFactory.livro("Matilda", 1988, 20.0, "Roald Dahl", "FANTASIA", false, 5);

            Object caju = ItemFactory.livro("Caju", 2000, 10.0, "Autor", "FANTASIA", false, 3);
            Object banana = ItemFactory.filme("banana", 2000, 15.0, "Diretor", 80, 1, 0, 2);

            return Stream.of(
                  cenario("Zorro, avatar (minúsculo) e Matilda, todos com 100.00: deve retornar avatar, Matilda, Zorro",
                        BibliotecaFactory.build(List.of(zorro, avatar, matilda)), List.of(avatar, matilda, zorro)),
                  cenario("Caju e banana (minúsculo), ambos com 30.00: deve retornar banana, Caju",
                        BibliotecaFactory.build(List.of(caju, banana)), List.of(banana, caju))
            );
        }
    }

    public static class SemFaturamentoESemRevista extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object shrek = ItemFactory.filme("Shrek", 2001, 10.0, "Andrew Adamson", 90, 1, 0, 2);
            Object encalhado = ItemFactory.livro("Encalhado", 2020, 40.0, "Autor", "ROMANCE", false, 0);

            Object up = ItemFactory.filme("Up: Altas Aventuras", 2009, 20.0, "Pete Docter", 96, 2, 0, 2);
            Object dominio = ItemFactory.filme("Domínio Público", 1950, 0.0, "Diretor", 70, 1, 0, 3);

            return Stream.of(
                  cenario("Revista, Encalhado (0 × 40.00, nunca emprestado) e Shrek (2 × 10.00 = 20.00): "
                              + "deve retornar Shrek, Encalhado, sem a revista",
                        BibliotecaFactory.build(List.of(
                              ItemFactory.revista("Veja", 2019, 20.0, 2601), encalhado, shrek)),
                        List.of(shrek, encalhado)),
                  cenario("Domínio Público (3 × 0.00, gratuito), revista e Up (2 × 20.00 = 40.00): "
                              + "deve retornar Up, Domínio Público, sem a revista",
                        BibliotecaFactory.build(List.of(
                              dominio, ItemFactory.revista("Revista Galileu", 2020, 30.0, 301), up)),
                        List.of(up, dominio))
            );
        }
    }
}
