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
import school.sptech.provider.filme.CalcularPrecoFinalProvider;
import school.sptech.provider.filme.CopiasProvider;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;
import school.sptech.util.ExceptionUtil;

@DisplayName("Filme")
public class FilmeTest {

    static Object criar(String titulo, Integer ano, Double precoBase, String diretor, Integer duracao, Integer copias)
          throws ReflectiveOperationException {
        Constructor<Filme> construtor;
        try {
            construtor = EncapsulamentoUtil.publico(Filme.class.getDeclaredConstructor(String.class, Integer.class, Double.class, String.class,
                  Integer.class, Integer.class));
        } catch (NoSuchMethodException e) {
            throw new AssertionError("Filme deve possuir o construtor (String titulo, Integer ano, Double precoBase, "
                  + "String diretor, Integer duracaoMinutos, Integer copias)");
        }
        return construtor.newInstance(titulo, ano, precoBase, diretor, duracao, copias);
    }

    static Method metodo(String nome, Class<?>... parametros) throws NoSuchMethodException {
        return EncapsulamentoUtil.publico(Filme.class.getDeclaredMethod(nome, parametros));
    }

    @Nested
    @DisplayName("Filme 1. Herança, Interface e Encapsulamento")
    class EstruturaTest {

        @Test
        @DisplayName("1. Deve herdar de Item e implementar Emprestavel")
        void test1() {
            assertAll(
                  () -> assertEquals(Item.class, Filme.class.getSuperclass(), "Filme deve herdar de Item"),
                  () -> assertTrue(Emprestavel.class.isAssignableFrom(Filme.class), "Filme deve implementar Emprestavel")
            );
        }

        @Test
        @DisplayName("2. Atributos privados e apenas getters")
        void test2() {
            assertAll(
                  () -> EncapsulamentoUtil.assertPossuiAtributos(Filme.class, "diretor", "duracaoMinutos", "copias",
                        "copiasEmprestadas", "totalEmprestimos"),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Filme.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Filme.class)
            );
        }

        @Test
        @DisplayName("3. Os getters devem retornar os valores dos atributos")
        void testGetters() throws ReflectiveOperationException {
            EncapsulamentoUtil.assertGettersRetornamAtributos(
                  ItemFactory.filme("Interestelar", 2014, 30.0, "Christopher Nolan", 169, 3, 2, 8));
        }
    }

    @Nested
    @DisplayName("Filme 2. Construtor")
    class ConstrutorTest {

        @Test
        @DisplayName("1. Construtor deve inicializar os atributos, sem cópias emprestadas e com total de empréstimos zero")
        void test1() throws ReflectiveOperationException {
            Object filme = criar("Interestelar", 2014, 30.0, "Christopher Nolan", 169, 2);

            assertAll(
                  () -> assertEquals("Interestelar", CampoUtil.campo(filme, "titulo"), "titulo incorreto"),
                  () -> assertEquals(2014, CampoUtil.campo(filme, "ano"), "ano incorreto"),
                  () -> assertEquals(30.0, CampoUtil.campo(filme, "precoBase"), "precoBase incorreto"),
                  () -> assertEquals("Christopher Nolan", CampoUtil.campo(filme, "diretor"), "diretor incorreto"),
                  () -> assertEquals(169, CampoUtil.campo(filme, "duracaoMinutos"), "duracaoMinutos incorreto"),
                  () -> assertEquals(2, CampoUtil.campo(filme, "copias"), "copias incorreto"),
                  () -> assertEquals(0, CampoUtil.campo(filme, "copiasEmprestadas"), "copiasEmprestadas deve começar com zero"),
                  () -> assertEquals(0, CampoUtil.campo(filme, "totalEmprestimos"), "totalEmprestimos deve começar com zero")
            );
        }

        @Test
        @DisplayName("2. Deve aplicar as validações de Item (título em branco)")
        void test2() {
            ExceptionUtil.assertLanca(DadoInvalidoException.class,
                  () -> criar("  ", 2014, 30.0, "Christopher Nolan", 169, 2));
        }
    }

    @Nested
    @DisplayName("Filme 3. Método - calcularPrecoFinal")
    class CalcularPrecoFinalTest {

        static void assertPreco(Object filme, Double esperado) throws ReflectiveOperationException {
            assertEquals(esperado, (Double) metodo("calcularPrecoFinal").invoke(filme), 0.01, "Preço final incorreto");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.AteCentoEVinte.class)
        @DisplayName("1. Filme com até 120 minutos deve custar o preço base")
        void test1(Object filme, Double esperado) throws ReflectiveOperationException {
            assertPreco(filme, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.MaisDeCentoEVinte.class)
        @DisplayName("2. Filme com mais de 120 minutos deve custar 10% a mais que o preço base")
        void test2(Object filme, Double esperado) throws ReflectiveOperationException {
            assertPreco(filme, esperado);
        }
    }

    @Nested
    @DisplayName("Filme 4. Métodos - estaEmprestado e emprestar")
    class CopiasTest {

        static void assertCopias(Object filme, Integer emprestadas, Integer total) {
            assertAll(
                  () -> assertEquals(emprestadas, CampoUtil.campo(filme, "copiasEmprestadas"), "copiasEmprestadas incorreto"),
                  () -> assertEquals(total, CampoUtil.campo(filme, "totalEmprestimos"), "totalEmprestimos incorreto")
            );
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CopiasProvider.Disponivel.class)
        @DisplayName("1. estaEmprestado deve retornar false quando houver cópia disponível")
        void test1(Object filme, Boolean esperado) throws ReflectiveOperationException {
            assertEquals(esperado, metodo("estaEmprestado").invoke(filme), "estaEmprestado incorreto");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CopiasProvider.Indisponivel.class)
        @DisplayName("2. estaEmprestado deve retornar true quando todas as cópias estiverem emprestadas")
        void test2(Object filme, Boolean esperado) throws ReflectiveOperationException {
            assertEquals(esperado, metodo("estaEmprestado").invoke(filme), "estaEmprestado incorreto");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CopiasProvider.Emprestar.class)
        @DisplayName("3. emprestar deve emprestar uma cópia e somar 1 no total de empréstimos")
        void test3(Object filme, Integer emprestadas, Integer total) throws ReflectiveOperationException {
            ExceptionUtil.assertNaoLanca(() -> metodo("emprestar").invoke(filme));
            assertCopias(filme, emprestadas, total);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CopiasProvider.SemCopia.class)
        @DisplayName("4. emprestar sem cópia disponível deve lançar EmprestavelIndisponivelException sem alterar nada")
        void test4(Object filme, Integer emprestadas, Integer total) throws ReflectiveOperationException {
            ExceptionUtil.assertLanca(EmprestavelIndisponivelException.class, () -> metodo("emprestar").invoke(filme));
            assertCopias(filme, emprestadas, total);
        }

    }

}
