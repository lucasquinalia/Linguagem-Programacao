package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.NaoEncontradoException;
import school.sptech.provider.biblioteca.AdicionarItemProvider;
import school.sptech.provider.biblioteca.BuscarDisponiveisProvider;
import school.sptech.provider.biblioteca.CadastrarUsuarioProvider;
import school.sptech.provider.biblioteca.EmprestarProvider;
import school.sptech.provider.biblioteca.GerarRankingFaturamentoProvider;
import school.sptech.provider.biblioteca.OrdenarPorPrecoFinalProvider;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ExceptionUtil;
import school.sptech.util.OrdenacaoManualUtil;

@DisplayName("Biblioteca")
public class BibliotecaTest {

    static Method metodo(String nome, Class<?>... parametros) throws NoSuchMethodException {
        return EncapsulamentoUtil.publico(Biblioteca.class.getDeclaredMethod(nome, parametros));
    }

    static List<?> lista(Object objeto, String campo) throws ReflectiveOperationException {
        return (List<?>) CampoUtil.campo(objeto, campo);
    }

    static String titulo(Object item) throws ReflectiveOperationException {
        return "\"" + CampoUtil.campo(item, "titulo") + "\"";
    }

    static void executar(Class<?> excecao, Executable acao) {
        if (excecao == null) {
            ExceptionUtil.assertNaoLanca(acao);
        } else {
            ExceptionUtil.assertLanca(excecao, acao);
        }
    }

    /**
     * Invoca um método de ordenação e confere o resultado e que a lista original de itens não mudou.
     */
    static void assertOrdenacao(Object biblioteca, String nomeMetodo, List<?> esperado)
          throws ReflectiveOperationException {
        List<?> original = new ArrayList<>(lista(biblioteca, "itens"));

        List<?> resposta = (List<?>) metodo(nomeMetodo).invoke(biblioteca);

        assertAll(
              () -> OrdenacaoManualUtil.assertOrdenacaoManual(Biblioteca.class, nomeMetodo),
              () -> assertIterableEquals(esperado, resposta, nomeMetodo + " retornou a ordem errada"),
              () -> assertIterableEquals(original, lista(biblioteca, "itens"),
                    nomeMetodo + " não pode alterar a ordem da lista original de itens")
        );
    }

    /**
     * Confere só a ordem retornada pelo método de ordenação (e que ele não usou ordenação pronta).
     */
    static void assertOrdem(Object biblioteca, String nomeMetodo, List<?> esperado) throws ReflectiveOperationException {
        List<?> resposta = (List<?>) metodo(nomeMetodo).invoke(biblioteca);

        assertAll(
              () -> OrdenacaoManualUtil.assertOrdenacaoManual(Biblioteca.class, nomeMetodo),
              () -> assertIterableEquals(esperado, resposta, nomeMetodo + " retornou a ordem errada")
        );
    }

    /**
     * Confere que o método de ordenação não alterou a lista original e retornou os mesmos itens dela.
     */
    static void assertListaOriginalIntacta(Object biblioteca, String nomeMetodo) throws ReflectiveOperationException {
        List<?> original = new ArrayList<>(lista(biblioteca, "itens"));

        List<?> resposta = (List<?>) metodo(nomeMetodo).invoke(biblioteca);

        assertAll(
              () -> OrdenacaoManualUtil.assertOrdenacaoManual(Biblioteca.class, nomeMetodo),
              () -> assertIterableEquals(original, lista(biblioteca, "itens"),
                    nomeMetodo + " não pode alterar a ordem da lista original de itens"),
              () -> assertEquals(original.size(), resposta == null ? 0 : resposta.size(),
                    nomeMetodo + " deve retornar todos os itens"),
              () -> assertTrue(resposta != null && resposta.containsAll(original),
                    nomeMetodo + " deve retornar os mesmos itens da biblioteca")
        );
    }

    @Nested
    @DisplayName("Biblioteca 1. Encapsulamento e Construtor")
    class EstruturaTest {

        @Test
        @DisplayName("1. Atributos privados e apenas getters")
        void test1() {
            assertAll(
                  () -> EncapsulamentoUtil.assertPossuiAtributos(Biblioteca.class, "nome", "itens", "usuarios"),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Biblioteca.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Biblioteca.class)
            );
        }

        @Test
        @DisplayName("3. As listas itens e usuarios devem ser final")
        void test4() {
            EncapsulamentoUtil.assertFinal(Biblioteca.class, "itens", "usuarios");
        }

        @Test
        @DisplayName("2. Construtor deve inicializar o nome e as listas vazias")
        void test2() throws ReflectiveOperationException {
            Object biblioteca;
            try {
                biblioteca = EncapsulamentoUtil.publico(Biblioteca.class.getDeclaredConstructor(String.class)).newInstance("Biblioteca SPTech");
            } catch (NoSuchMethodException e) {
                throw new AssertionError("Biblioteca deve possuir o construtor (String nome)");
            }

            assertAll(
                  () -> assertEquals("Biblioteca SPTech", CampoUtil.campo(biblioteca, "nome"), "nome incorreto"),
                  () -> assertIterableEquals(List.of(), lista(biblioteca, "itens"), "itens deve começar vazia"),
                  () -> assertIterableEquals(List.of(), lista(biblioteca, "usuarios"), "usuarios deve começar vazia")
            );
        }

        @Test
        @DisplayName("4. Os getters devem retornar os valores dos atributos")
        void testGetters() throws ReflectiveOperationException {
            EncapsulamentoUtil.assertGettersRetornamAtributos(new school.sptech.provider.BibliotecaFixture().biblioteca);
        }
    }

    @Nested
    @DisplayName("Biblioteca 2. Método - cadastrarUsuario")
    class CadastrarUsuarioTest {

        static void cadastrar(Object biblioteca, Object usuario, Class<?> excecao, List<?> esperado)
              throws ReflectiveOperationException {
            executar(excecao, () -> metodo("cadastrarUsuario", Usuario.class).invoke(biblioteca, usuario));

            assertIterableEquals(esperado, lista(biblioteca, "usuarios"), "Lista de usuários incorreta");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CadastrarUsuarioProvider.Cadastra.class)
        @DisplayName("1. Deve adicionar o usuário no final da lista")
        void test1(Object biblioteca, Object usuario, List<?> esperado) throws ReflectiveOperationException {
            cadastrar(biblioteca, usuario, null, esperado);
        }
    }

    @Nested
    @DisplayName("Biblioteca 3. Método - adicionarItem")
    class AdicionarItemTest {

        static void adicionar(Object biblioteca, Object item, Class<?> excecao, List<?> esperado)
              throws ReflectiveOperationException {
            executar(excecao, () -> metodo("adicionarItem", Item.class).invoke(biblioteca, item));

            assertIterableEquals(esperado, lista(biblioteca, "itens"), "Lista de itens incorreta");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(AdicionarItemProvider.Adiciona.class)
        @DisplayName("1. Deve adicionar o item no final da lista")
        void test1(Object biblioteca, Object item, List<?> esperado) throws ReflectiveOperationException {
            adicionar(biblioteca, item, null, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(AdicionarItemProvider.TituloRepetido.class)
        @DisplayName("2. Deve lançar DadoInvalidoException para título já cadastrado, ignorando maiúsculas e minúsculas")
        void test2(Object biblioteca, Object item, List<?> esperado) throws ReflectiveOperationException {
            adicionar(biblioteca, item, DadoInvalidoException.class, esperado);
        }
    }

    @Nested
    @DisplayName("Biblioteca 4. Método - buscarDisponiveis")
    class BuscarDisponiveisTest {

        static void disponiveis(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertIterableEquals(esperado, (List<?>) metodo("buscarDisponiveis").invoke(biblioteca),
                  "Itens disponíveis incorretos");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(BuscarDisponiveisProvider.Disponiveis.class)
        @DisplayName("1. Deve retornar os livros e filmes disponíveis, na ordem da lista")
        void test1(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            disponiveis(biblioteca, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(BuscarDisponiveisProvider.IgnoraIndisponiveis.class)
        @DisplayName("2. Não deve retornar revistas nem itens emprestados")
        void test2(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            disponiveis(biblioteca, esperado);
        }
    }

    @Nested
    @DisplayName("Biblioteca 5. Método - ordenarPorPrecoFinal")
    class OrdenarPorPrecoFinalTest {

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(OrdenarPorPrecoFinalProvider.Ordena.class)
        @DisplayName("1. Deve ordenar do menor para o maior preço final")
        void test1(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdem(biblioteca, "ordenarPorPrecoFinal", esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(OrdenarPorPrecoFinalProvider.Ordena.class)
        @DisplayName("2. Não deve alterar a ordem da lista original de itens")
        void test2(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertListaOriginalIntacta(biblioteca, "ordenarPorPrecoFinal");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(OrdenarPorPrecoFinalProvider.PrecoFinal.class)
        @DisplayName("3. Deve ordenar pelo preço final e não pelo preço base")
        void test3(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdem(biblioteca, "ordenarPorPrecoFinal", esperado);
        }
    }

    @Nested
    @DisplayName("Biblioteca 6. Método - emprestar")
    class EmprestarTest {

        static Object[] emprestar(Object biblioteca, String titulo, String nomeUsuario, Class<?> excecao)
              throws NoSuchMethodException {
            Method emprestar = metodo("emprestar", String.class, String.class);
            Object[] resposta = new Object[1];

            executar(excecao, () -> resposta[0] = emprestar.invoke(biblioteca, titulo, nomeUsuario));
            return resposta;
        }

        static void assertNadaMudou(Object usuario, List<?> emprestimos, Object item, Integer total) {
            assertAll(
                  () -> assertIterableEquals(emprestimos, lista(usuario, "itensEmprestados"),
                        "Os empréstimos do usuário não deveriam mudar"),
                  () -> {
                      if (item != null) {
                          assertEquals(total, CampoUtil.campo(item, "totalEmprestimos"),
                                titulo(item) + " não deveria ser emprestado");
                      }
                  }
            );
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.Empresta.class)
        @DisplayName("1. Deve emprestar o item (somando 1 no total de empréstimos do item) e retornar true")
        void test1(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            Object[] resposta = emprestar(biblioteca, titulo, nomeUsuario, null);

            assertAll(
                  () -> assertEquals(true, resposta[0], "Retorno do emprestar incorreto"),
                  () -> assertEquals(total, CampoUtil.campo(item, "totalEmprestimos"),
                        "totalEmprestimos de " + titulo(item) + " incorreto")
            );
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.Empresta.class)
        @DisplayName("2. Deve adicionar o item na lista de empréstimos do usuário")
        void test2(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            emprestar(biblioteca, titulo, nomeUsuario, null);

            assertIterableEquals(emprestimos, lista(usuario, "itensEmprestados"),
                  "Lista de empréstimos do usuário incorreta");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.UsuarioInexistente.class)
        @DisplayName("3. Deve lançar NaoEncontradoException quando o usuário não existir")
        void test3(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            emprestar(biblioteca, titulo, nomeUsuario, NaoEncontradoException.class);
            assertNadaMudou(usuario, emprestimos, item, total);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.ItemInexistente.class)
        @DisplayName("4. Deve lançar NaoEncontradoException quando o item não existir")
        void test4(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            emprestar(biblioteca, titulo, nomeUsuario, NaoEncontradoException.class);
            assertNadaMudou(usuario, emprestimos, item, total);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.NaoEmprestavel.class)
        @DisplayName("5. Deve lançar DadoInvalidoException quando o item não for emprestável")
        void test5(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            emprestar(biblioteca, titulo, nomeUsuario, DadoInvalidoException.class);
            assertNadaMudou(usuario, emprestimos, item, total);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.LimiteAtingido.class)
        @DisplayName("6. Deve lançar DadoInvalidoException quando o usuário já estiver com R$ 300,00 ou mais em valor de reposição")
        void test6(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            emprestar(biblioteca, titulo, nomeUsuario, DadoInvalidoException.class);
            assertNadaMudou(usuario, emprestimos, item, total);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarProvider.Indisponivel.class)
        @DisplayName("7. Item indisponível deve retornar false, sem lançar exception nem alterar nada")
        void test7(Object biblioteca, String titulo, String nomeUsuario, Object usuario, List<?> emprestimos,
              Object item, Integer total) throws ReflectiveOperationException {
            Object[] resposta = emprestar(biblioteca, titulo, nomeUsuario, null);

            assertEquals(false, resposta[0], "Retorno do emprestar incorreto");
            assertNadaMudou(usuario, emprestimos, item, total);
        }
    }

    @Nested
    @DisplayName("Biblioteca 7. Método - gerarRankingFaturamento")
    class GerarRankingFaturamentoTest {

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(GerarRankingFaturamentoProvider.Ordena.class)
        @DisplayName("1. Deve ordenar do maior para o menor faturamento, sem alterar a lista original")
        void test1(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdenacao(biblioteca, "gerarRankingFaturamento", esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(GerarRankingFaturamentoProvider.PrecoFinal.class)
        @DisplayName("2. O faturamento deve usar o preço final de cada item")
        void test2(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdenacao(biblioteca, "gerarRankingFaturamento", esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(GerarRankingFaturamentoProvider.Empate.class)
        @DisplayName("3. Em caso de empate, deve ordenar pelo título (A-Z)")
        void test3(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdenacao(biblioteca, "gerarRankingFaturamento", esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(GerarRankingFaturamentoProvider.EmpateIgnorandoCaixa.class)
        @DisplayName("4. No desempate pelo título, deve ignorar maiúsculas e minúsculas")
        void test4(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdenacao(biblioteca, "gerarRankingFaturamento", esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(GerarRankingFaturamentoProvider.SemFaturamentoESemRevista.class)
        @DisplayName("5. Deve incluir os emprestáveis sem faturamento e não deve incluir revistas")
        void test5(Object biblioteca, List<?> esperado) throws ReflectiveOperationException {
            assertOrdenacao(biblioteca, "gerarRankingFaturamento", esperado);
        }
    }
}
