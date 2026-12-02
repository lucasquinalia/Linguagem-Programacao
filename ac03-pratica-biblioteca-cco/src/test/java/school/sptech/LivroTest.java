package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.junit.jupiter.api.DisplayName;
import school.sptech.factory.ItemFactory;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.EmprestavelIndisponivelException;
import school.sptech.provider.livro.CalcularPrecoFinalProvider;
import school.sptech.provider.livro.EmprestarDevolverProvider;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ExceptionUtil;

@DisplayName("Livro")
public class LivroTest {

    static Object criar(Object p0, Object p1, Object p2, Object p3, Object p4) throws ReflectiveOperationException {
        Constructor<Livro> construtor;
        try {
            construtor = EncapsulamentoUtil.publico(Livro.class.getDeclaredConstructor(String.class, Integer.class, Double.class, String.class, Genero.class));
        } catch (NoSuchMethodException e) {
            throw new AssertionError("Livro deve possuir o construtor (String titulo, Integer ano, Double precoBase, String autor, Genero genero)");
        }
        return construtor.newInstance(p0, p1, p2, p3, p4);
    }

    static Method metodo(String nome, Class<?>... parametros) throws NoSuchMethodException {
        return EncapsulamentoUtil.publico(Livro.class.getDeclaredMethod(nome, parametros));
    }

    @Nested
    @DisplayName("Livro 1. Herança, Interface e Encapsulamento")
    class EstruturaTest {

        @Test
        @DisplayName("1. Deve herdar de Item e implementar Emprestavel")
        void test1() {
            assertAll(
                  () -> assertEquals(Item.class, Livro.class.getSuperclass(), "Livro deve herdar de Item"),
                  () -> assertTrue(Emprestavel.class.isAssignableFrom(Livro.class),
                        "Livro deve implementar Emprestavel")
            );
        }

        @Test
        @DisplayName("2. Atributos privados e apenas getters (o estado de empréstimo é lido pelo estaEmprestado)")
        void test2() {
            assertAll(
                  () -> EncapsulamentoUtil.assertPossuiAtributos(Livro.class, "autor", "genero", "emprestado", "totalEmprestimos"),
                  () -> EncapsulamentoUtil.assertTipoAtributo(Livro.class, "genero", Genero.class),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Livro.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Livro.class, "emprestado")
            );
        }

        @Test
        @DisplayName("3. Os getters devem retornar os valores dos atributos")
        void testGetters() throws ReflectiveOperationException {
            EncapsulamentoUtil.assertGettersRetornamAtributos(
                  ItemFactory.livro("Duna", 1965, 99.9, "Frank Herbert", "FICCAO", true, 7));
            assertAll(
                  () -> assertEquals(true, Livro.class.getMethod("estaEmprestado").invoke(
                        ItemFactory.livro("Duna", 1965, 99.9, "Frank Herbert", "FICCAO", true, 7)),
                        "estaEmprestado deve retornar true para livro emprestado"),
                  () -> assertEquals(false, Livro.class.getMethod("estaEmprestado").invoke(
                        ItemFactory.livro("O Hobbit", 1937, 50.0, "J.R.R. Tolkien", "FANTASIA", false, 3)),
                        "estaEmprestado deve retornar false para livro disponível")
            );
        }
    }

    @Nested
    @DisplayName("Livro 2. Construtor")
    class ConstrutorTest {

        @Test
        @DisplayName("1. Construtor deve inicializar os atributos, sem empréstimo e com total de empréstimos zero")
        void test1() throws ReflectiveOperationException {
            Object objeto = criar("O Hobbit", 1937, 50.0, "J.R.R. Tolkien", EnumConstantMapping.getEnumConstant(Genero.class, "FANTASIA"));

            assertAll(
                  () -> assertEquals("O Hobbit", CampoUtil.campo(objeto, "titulo"), "titulo incorreto"),
                  () -> assertEquals(1937, CampoUtil.campo(objeto, "ano"), "ano incorreto"),
                  () -> assertEquals(50.0, CampoUtil.campo(objeto, "precoBase"), "precoBase incorreto"),
                  () -> assertEquals("J.R.R. Tolkien", CampoUtil.campo(objeto, "autor"), "autor incorreto"),
                  () -> assertEquals(EnumConstantMapping.getEnumConstant(Genero.class, "FANTASIA"),
                        CampoUtil.campo(objeto, "genero"), "genero incorreto"),
                  () -> assertEquals(false, CampoUtil.campo(objeto, "emprestado"), "emprestado deve começar false"),
                  () -> assertEquals(0, CampoUtil.campo(objeto, "totalEmprestimos"),
                        "totalEmprestimos deve começar com zero")
            );
        }

        @Test
        @DisplayName("2. Deve aplicar as validações de Item (título em branco)")
        void test2() {
            ExceptionUtil.assertLanca(DadoInvalidoException.class, () -> criar("  ", 1937, 50.0, "J.R.R. Tolkien", EnumConstantMapping.getEnumConstant(Genero.class, "FANTASIA")));
        }
    }

    @Nested
    @DisplayName("Livro 3. Método - calcularPrecoFinal")
    class CalcularPrecoFinalTest {

        static void assertPreco(Object objeto, Double esperado) throws ReflectiveOperationException {
            assertEquals(esperado, (Double) metodo("calcularPrecoFinal").invoke(objeto), 0.01, "Preço final incorreto");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.DescontoGenero.class)
        @DisplayName("1. Deve aplicar o desconto do gênero no preço base")
        void test1(Object objeto, Double esperado) throws ReflectiveOperationException {
            assertPreco(objeto, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.Popular.class)
        @DisplayName("2. Livro com mais de 10 empréstimos deve custar 10% a mais sobre o valor com desconto")
        void test2(Object objeto, Double esperado) throws ReflectiveOperationException {
            assertPreco(objeto, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.LimitePopular.class)
        @DisplayName("3. Livro com exatamente 10 empréstimos não deve ter o acréscimo")
        void test3(Object objeto, Double esperado) throws ReflectiveOperationException {
            assertPreco(objeto, esperado);
        }
    }

    @Nested
    @DisplayName("Livro 4. Método - emprestar")
    class EmprestarDevolverTest {

        static void assertEstado(Object objeto, Boolean emprestado, Integer total) {
            assertAll(
                  () -> assertEquals(emprestado, metodo("estaEmprestado").invoke(objeto),
                        "Estado de empréstimo (estaEmprestado) incorreto"),
                  () -> assertEquals(total, CampoUtil.campo(objeto, "totalEmprestimos"), "totalEmprestimos incorreto")
            );
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarDevolverProvider.Emprestar.class)
        @DisplayName("1. emprestar deve marcar como emprestado e somar 1 no total de empréstimos")
        void test1(Object objeto, Boolean emprestado, Integer total) throws ReflectiveOperationException {
            ExceptionUtil.assertNaoLanca(() -> metodo("emprestar").invoke(objeto));
            assertEstado(objeto, emprestado, total);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestarDevolverProvider.JaEmprestado.class)
        @DisplayName("2. emprestar um item já emprestado deve lançar EmprestavelIndisponivelException sem contar o empréstimo")
        void test2(Object objeto, Boolean emprestado, Integer total) throws ReflectiveOperationException {
            ExceptionUtil.assertLanca(EmprestavelIndisponivelException.class, () -> metodo("emprestar").invoke(objeto));
            assertEstado(objeto, emprestado, total);
        }
    }
}
