package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.factory.CatalogoFactory;
import school.sptech.factory.JogoFactory;
import school.sptech.provider.catalogo.AdicionarDlcNoJogoNaoEncontradoProvider;
import school.sptech.provider.catalogo.AdicionarDlcNoJogoProvider;
import school.sptech.provider.catalogo.AdicionarJogoProvider;
import school.sptech.provider.catalogo.AdicionarPlataformaProvider;
import school.sptech.provider.catalogo.BuscarDlcPorNomeProvider;
import school.sptech.provider.catalogo.BuscarJogoExclusivoProvider;
import school.sptech.provider.catalogo.BuscarJogoPorGeneroProvider;
import school.sptech.provider.catalogo.BuscarJogoPorNomeProvider;
import school.sptech.provider.catalogo.BuscarJogoPorPlataformaProvider;
import school.sptech.provider.catalogo.BuscarJogoQueTemDlcProvider;
import school.sptech.provider.catalogo.BuscarJogosMaisBaratosQueProvider;
import school.sptech.provider.catalogo.CalcularMediaPrecoProvider;
import school.sptech.provider.catalogo.CalcularPrecoTotalProvider;
import school.sptech.provider.catalogo.ExisteJogoDoGeneroProvider;
import school.sptech.provider.catalogo.OrdenarJogosPorNomeProvider;
import school.sptech.provider.catalogo.RemoverPlataformaProvider;
import school.sptech.provider.catalogo.Top3EmpresasQueMaisTemJogosProvider;
import school.sptech.provider.catalogo.TodosJogosSaoMaisCaroQueProvider;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ObjectFieldMapping;

@DisplayName("Catalogo")
public class CatalogoTest {

    @Nested
    @DisplayName("Catalogo 1. Método - adicionarJogo")
    class AdicionarJogoTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(AdicionarJogoProvider.class)
        @DisplayName("Deve adicionar o jogo ao final da lista de jogos")
        void test1(Object catalogo, Object jogo, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("adicionarJogo", Jogo.class);

            metodo.invoke(catalogo, jogo);

            ObjectFieldMapping<Catalogo> mapping = new ObjectFieldMapping<>(Catalogo.class);

            assertIterableEquals(expected, (List<?>) mapping.get("jogos").get(catalogo),
                  "A lista de jogos deve conter o jogo adicionado ao final");
        }
    }

    @Nested
    @DisplayName("Catalogo 2. Método - existeJogoDoGenero")
    class ExisteJogoDoGeneroTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(ExisteJogoDoGeneroProvider.class)
        @DisplayName("Deve retornar se existe pelo menos um jogo do gênero informado")
        void test1(Object catalogo, String genero, Boolean expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("existeJogoDoGenero", Genero.class);

            Genero generoEnum = EnumConstantMapping.getEnumConstant(Genero.class, genero);
            Object resposta = metodo.invoke(catalogo, generoEnum);

            assertEquals(expected, resposta,
                  "Deve retornar true apenas se existir um jogo do gênero informado");
        }
    }

    @Nested
    @DisplayName("Catalogo 3. Método - todosJogosSaoMaisCaroQue")
    class TodosJogosSaoMaisCaroQueTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(TodosJogosSaoMaisCaroQueProvider.class)
        @DisplayName("Deve retornar se todos os jogos custam mais que o preço de corte")
        void test1(Object catalogo, Double precoDeCorte, Boolean expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("todosJogosSaoMaisCaroQue",
                  Double.class);

            Object resposta = metodo.invoke(catalogo, precoDeCorte);

            assertEquals(expected, resposta,
                  "Deve retornar true apenas se todos os jogos custarem mais que o preço de corte");
        }
    }

    @Nested
    @DisplayName("Catalogo 4. Método - buscarJogosMaisBaratosQue")
    class BuscarJogosMaisBaratosQueTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(BuscarJogosMaisBaratosQueProvider.class)
        @DisplayName("Deve retornar os jogos com preço menor que o preço de corte")
        void test1(Object catalogo, Double precoDeCorte, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarJogosMaisBaratosQue",
                  Double.class);

            List<?> resposta = (List<?>) metodo.invoke(catalogo, precoDeCorte);

            assertIterableEquals(expected, resposta,
                  "Deve retornar os jogos mais baratos que o preço de corte, na ordem do catálogo");
        }
    }

    @Nested
    @DisplayName("Catalogo 5. Método - buscarJogoPorGenero")
    class BuscarJogoPorGeneroTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(BuscarJogoPorGeneroProvider.class)
        @DisplayName("Deve retornar os jogos que possuem o gênero informado")
        void test1(Object catalogo, String genero, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarJogoPorGenero", Genero.class);

            Genero generoEnum = EnumConstantMapping.getEnumConstant(Genero.class, genero);
            List<?> resposta = (List<?>) metodo.invoke(catalogo, generoEnum);

            assertIterableEquals(expected, resposta,
                  "Deve retornar os jogos do gênero informado, na ordem do catálogo");
        }
    }

    @Nested
    @DisplayName("Catalogo 6. Método - buscarJogoExclusivo")
    class BuscarJogoExclusivoTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(BuscarJogoExclusivoProvider.class)
        @DisplayName("Deve retornar os jogos exclusivos")
        void test1(Object catalogo, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarJogoExclusivo");

            List<?> resposta = (List<?>) metodo.invoke(catalogo);

            assertIterableEquals(expected, resposta,
                  "Deve retornar os jogos exclusivos, na ordem do catálogo");
        }
    }

    @Nested
    @DisplayName("Catalogo 7. Método - buscarJogoPorNome")
    class BuscarJogoPorNomeTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(BuscarJogoPorNomeProvider.class)
        @DisplayName("Deve retornar o primeiro jogo com o nome informado ou null")
        void test1(Object catalogo, String nome, Object expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarJogoPorNome", String.class);

            Object resposta = metodo.invoke(catalogo, nome);

            assertSame(expected, resposta,
                  "Deve retornar o primeiro jogo com o nome informado, ou null se não encontrar");
        }
    }

    @Nested
    @DisplayName("Catalogo 8. Método - calcularPrecoTotalTodosJogos")
    class CalcularPrecoTotalTodosJogosTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(CalcularPrecoTotalProvider.class)
        @DisplayName("Deve retornar a soma dos preços de todos os jogos")
        void test1(Object catalogo, Double expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("calcularPrecoTotalTodosJogos");

            Double resposta = (Double) metodo.invoke(catalogo);

            assertEquals(expected.doubleValue(), resposta.doubleValue(), 0.01,
                  "Deve retornar a soma dos preços de todos os jogos");
        }
    }

    @Nested
    @DisplayName("Catalogo 9. Método - calcularMediaPrecoTodosJogos")
    class CalcularMediaPrecoTodosJogosTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(CalcularMediaPrecoProvider.class)
        @DisplayName("Deve retornar a média dos preços de todos os jogos")
        void test1(Object catalogo, Double expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("calcularMediaPrecoTodosJogos");

            Double resposta = (Double) metodo.invoke(catalogo);

            assertEquals(expected.doubleValue(), resposta.doubleValue(), 0.01,
                  "Deve retornar a média dos preços de todos os jogos");
        }
    }

    @Nested
    @DisplayName("Catalogo 10. Método - ordenarJogosPorNome")
    class OrdenarJogosPorNomeTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(OrdenarJogosPorNomeProvider.class)
        @DisplayName("Deve retornar os jogos ordenados pelo nome")
        void test1(Object catalogo, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("ordenarJogosPorNome");

            List<?> resposta = (List<?>) metodo.invoke(catalogo);

            assertIterableEquals(expected, resposta,
                  "Deve retornar os jogos em ordem alfabética pelo nome");
        }

        @Test
        @DisplayName("Não deve alterar a ordem da lista de jogos do catálogo")
        void test2() throws ReflectiveOperationException {
            Object jogoC = JogoFactory.build("C", 10.0, List.of("ACAO"), List.of(), "Dev");
            Object jogoA = JogoFactory.build("A", 10.0, List.of("ACAO"), List.of(), "Dev");
            Object jogoB = JogoFactory.build("B", 10.0, List.of("ACAO"), List.of(), "Dev");

            Object catalogo = CatalogoFactory.build(List.of(jogoC, jogoA, jogoB));
            Method metodo = Catalogo.class.getDeclaredMethod("ordenarJogosPorNome");

            metodo.invoke(catalogo);

            ObjectFieldMapping<Catalogo> mapping = new ObjectFieldMapping<>(Catalogo.class);

            assertIterableEquals(List.of(jogoC, jogoA, jogoB),
                  (List<?>) mapping.get("jogos").get(catalogo),
                  "A lista de jogos do catálogo não deve ser alterada");
        }
    }

    @Nested
    @DisplayName("Catalogo 11. Método - buscarDlcPorNome")
    class BuscarDlcPorNomeTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(BuscarDlcPorNomeProvider.class)
        @DisplayName("Deve retornar a primeira DLC com o nome informado ou null")
        void test1(Object catalogo, String nome, Object expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarDlcPorNome", String.class);

            Object resposta = metodo.invoke(catalogo, nome);

            assertSame(expected, resposta,
                  "Deve retornar a primeira DLC com o nome informado, ou null se não encontrar");
        }
    }

    @Nested
    @DisplayName("Catalogo 12. Método - adicionarDlcNoJogo")
    class AdicionarDlcNoJogoTest {

        @ParameterizedTest(name = "{index}. {6}")
        @ArgumentsSource(AdicionarDlcNoJogoProvider.class)
        @DisplayName("Deve adicionar ao final do catálogo uma DLC com os dados do jogo")
        void test1(Object catalogo, Object jogoOriginal, String nomeJogo, String nomeDlc,
              Double precoDlc, String conteudo, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("adicionarDlcNoJogo", String.class,
                  String.class, Double.class, String.class);

            ObjectFieldMapping<Catalogo> mapping = new ObjectFieldMapping<>(Catalogo.class);
            List<?> antes = new ArrayList<>((List<?>) mapping.get("jogos").get(catalogo));

            metodo.invoke(catalogo, nomeJogo, nomeDlc, precoDlc, conteudo);

            List<?> depois = (List<?>) mapping.get("jogos").get(catalogo);

            assertEquals(antes.size() + 1, depois.size(),
                  "Deve adicionar exatamente uma DLC ao catálogo");
            assertTrue(depois.get(depois.size() - 1) instanceof Dlc,
                  "O item adicionado ao final do catálogo deve ser uma Dlc");

            Jogo jogo = (Jogo) jogoOriginal;
            Dlc dlc = (Dlc) depois.get(depois.size() - 1);

            assertAll(
                  () -> assertIterableEquals(antes, depois.subList(0, antes.size()),
                        "Os jogos que já estavam no catálogo devem ser mantidos"),
                  () -> assertEquals(nomeDlc, dlc.getNome(), "A DLC deve ter o nome informado"),
                  () -> assertEquals(precoDlc, dlc.getPreco(), "A DLC deve ter o preço informado"),
                  () -> assertEquals(conteudo, dlc.getConteudo(),
                        "A DLC deve ter o conteúdo informado"),
                  () -> assertEquals(jogo.getDesenvolvedora(), dlc.getDesenvolvedora(),
                        "A DLC deve ter a mesma desenvolvedora do jogo"),
                  () -> assertIterableEquals(jogo.getGeneros(), dlc.getGeneros(),
                        "A DLC deve ter os mesmos gêneros do jogo"),
                  () -> assertNotSame(jogo.getGeneros(), dlc.getGeneros(),
                        "A DLC deve ter uma cópia da lista de gêneros do jogo"),
                  () -> assertIterableEquals(jogo.getPlataformas(), dlc.getPlataformas(),
                        "A DLC deve ter as mesmas plataformas do jogo"),
                  () -> assertNotSame(jogo.getPlataformas(), dlc.getPlataformas(),
                        "A DLC deve ter uma cópia da lista de plataformas do jogo")
            );
        }

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(AdicionarDlcNoJogoNaoEncontradoProvider.class)
        @DisplayName("Não deve alterar o catálogo se o jogo não for encontrado")
        void test2(Object catalogo, String nomeJogo, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("adicionarDlcNoJogo", String.class,
                  String.class, Double.class, String.class);

            ObjectFieldMapping<Catalogo> mapping = new ObjectFieldMapping<>(Catalogo.class);
            List<?> antes = new ArrayList<>((List<?>) mapping.get("jogos").get(catalogo));

            metodo.invoke(catalogo, nomeJogo, "Nova DLC", 50.0, "Conteudo");

            assertIterableEquals(antes, (List<?>) mapping.get("jogos").get(catalogo),
                  "O catálogo não deve ser alterado se o jogo não for encontrado");
        }
    }

    @Nested
    @DisplayName("Catalogo 13. Método - adicionarPlataforma")
    class AdicionarPlataformaTest {

        @ParameterizedTest(name = "{index}. {4}")
        @ArgumentsSource(AdicionarPlataformaProvider.class)
        @DisplayName("Deve adicionar a plataforma apenas aos jogos informados")
        void test1(Object catalogo, Object plataforma, List<String> nomeJogos, List<?> expected,
              String cenario) throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("adicionarPlataforma",
                  Plataforma.class, List.class);

            metodo.invoke(catalogo, plataforma, nomeJogos);

            ObjectFieldMapping<Catalogo> mapping = new ObjectFieldMapping<>(Catalogo.class);
            List<?> jogos = (List<?>) mapping.get("jogos").get(catalogo);

            Stream<Executable> validacoes = IntStream.range(0, jogos.size())
                  .mapToObj(i -> () -> assertIterableEquals((List<?>) expected.get(i),
                        ((Jogo) jogos.get(i)).getPlataformas(),
                        "As plataformas do jogo '" + ((Jogo) jogos.get(i)).getNome()
                              + "' não estão corretas"));

            assertAll(validacoes);
        }
    }

    @Nested
    @DisplayName("Catalogo 14. Método - removerPlataforma")
    class RemoverPlataformaTest {

        @ParameterizedTest(name = "{index}. {4}")
        @ArgumentsSource(RemoverPlataformaProvider.class)
        @DisplayName("Deve remover a plataforma apenas dos jogos informados")
        void test1(Object catalogo, Object plataforma, List<String> nomeJogos, List<?> expected,
              String cenario) throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("removerPlataforma",
                  Plataforma.class, List.class);

            metodo.invoke(catalogo, plataforma, nomeJogos);

            ObjectFieldMapping<Catalogo> mapping = new ObjectFieldMapping<>(Catalogo.class);
            List<?> jogos = (List<?>) mapping.get("jogos").get(catalogo);

            Stream<Executable> validacoes = IntStream.range(0, jogos.size())
                  .mapToObj(i -> () -> assertIterableEquals((List<?>) expected.get(i),
                        ((Jogo) jogos.get(i)).getPlataformas(),
                        "As plataformas do jogo '" + ((Jogo) jogos.get(i)).getNome()
                              + "' não estão corretas"));

            assertAll(validacoes);
        }
    }

    @Nested
    @DisplayName("Catalogo 15. Método - buscarJogoPorPlataforma")
    class BuscarJogoPorPlataformaTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(BuscarJogoPorPlataformaProvider.class)
        @DisplayName("Deve retornar os jogos disponíveis na plataforma informada")
        void test1(Object catalogo, Object plataforma, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarJogoPorPlataforma",
                  Plataforma.class);

            List<?> resposta = (List<?>) metodo.invoke(catalogo, plataforma);

            assertIterableEquals(expected, resposta,
                  "Deve retornar os jogos da plataforma informada, na ordem do catálogo");
        }
    }

    @Nested
    @DisplayName("Catalogo 16. Método - buscarJogoQueTemDlc (Desafio)")
    class BuscarJogoQueTemDlcTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(BuscarJogoQueTemDlcProvider.class)
        @DisplayName("Deve retornar os jogos que possuem pelo menos uma DLC")
        void test1(Object catalogo, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("buscarJogoQueTemDlc");

            List<?> resposta = (List<?>) metodo.invoke(catalogo);

            assertIterableEquals(expected, resposta,
                  "Deve retornar os jogos que possuem DLC, na ordem do catálogo");
        }
    }

    @Nested
    @DisplayName("Catalogo 17. Método - top3EmpresasQueMaisTemJogos (Desafio)")
    class Top3EmpresasQueMaisTemJogosTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(Top3EmpresasQueMaisTemJogosProvider.class)
        @DisplayName("Deve retornar as três desenvolvedoras com mais jogos")
        void test1(Object catalogo, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Catalogo.class.getDeclaredMethod("top3EmpresasQueMaisTemJogos");

            List<?> resposta = (List<?>) metodo.invoke(catalogo);

            assertIterableEquals(expected, resposta,
                  "Deve retornar as três desenvolvedoras com mais jogos, desempatando pelo nome");
        }
    }
}
