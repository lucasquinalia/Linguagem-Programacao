package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Modifier;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.StubMethod;
import net.bytebuddy.matcher.ElementMatchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.exception.DadoInvalidoException;
import school.sptech.provider.item.ConstrutorProvider;
import school.sptech.provider.item.ValorReposicaoProvider;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;
import school.sptech.util.ExceptionUtil;

@DisplayName("Item")
public class ItemTest {

    /**
     * Cria uma subclasse "vazia" de Item só para testar o construtor da classe abstrata.
     */
    static Object criar(String titulo, Integer ano, Double precoBase) throws ReflectiveOperationException {
        Class<? extends Item> subclasse = new ByteBuddy()
              .subclass(Item.class, ConstructorStrategy.Default.IMITATE_SUPER_CLASS_PUBLIC)
              .method(ElementMatchers.isAbstract()).intercept(StubMethod.INSTANCE)
              .make()
              .load(Item.class.getClassLoader(), ClassLoadingStrategy.Default.INJECTION)
              .getLoaded();

        try {
            return subclasse.getDeclaredConstructor(String.class, Integer.class, Double.class)
                  .newInstance(titulo, ano, precoBase);
        } catch (NoSuchMethodException e) {
            throw new AssertionError("Item deve possuir o construtor (String titulo, Integer ano, Double precoBase)");
        }
    }

    @Nested
    @DisplayName("Item 1. Classe abstrata e Encapsulamento")
    class EstruturaTest {

        @Test
        @DisplayName("1. Deve ser abstrata, com o método abstrato calcularPrecoFinal")
        void test1() {
            assertAll(
                  () -> assertTrue(Modifier.isAbstract(Item.class.getModifiers()), "Item deve ser abstrata"),
                  () -> EncapsulamentoUtil.assertRetorno(Item.class, Double.class, "calcularPrecoFinal"),
                  () -> assertTrue(Modifier.isAbstract(
                        Item.class.getDeclaredMethod("calcularPrecoFinal").getModifiers()),
                        "calcularPrecoFinal deve ser abstrato")
            );
        }

        @Test
        @DisplayName("2. Atributos privados e apenas getters")
        void test2() {
            assertAll(
                  () -> EncapsulamentoUtil.assertPossuiAtributos(Item.class, "titulo", "ano", "precoBase"),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Item.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Item.class)
            );
        }
    }

    @Nested
    @DisplayName("Item 2. Construtor")
    class ConstrutorTest {

        @Test
        @DisplayName("1. Construtor deve inicializar os atributos")
        void test1() throws ReflectiveOperationException {
            Object item = criar("O Hobbit", 1937, 50.0);

            assertAll(
                  () -> assertEquals("O Hobbit", CampoUtil.campo(item, "titulo"), "titulo incorreto"),
                  () -> assertEquals(1937, CampoUtil.campo(item, "ano"), "ano incorreto"),
                  () -> assertEquals(50.0, CampoUtil.campo(item, "precoBase"), "precoBase incorreto")
            );
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(ConstrutorProvider.Limites.class)
        @DisplayName("2. Deve aceitar os valores no limite (ano 1900 e preço base 0.00)")
        void test2(String titulo, Integer ano, Double precoBase) {
            ExceptionUtil.assertNaoLanca(() -> criar(titulo, ano, precoBase));
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(ConstrutorProvider.TituloInvalido.class)
        @DisplayName("3. Deve lançar DadoInvalidoException para título nulo ou em branco")
        void test3(String titulo, Integer ano, Double precoBase) {
            ExceptionUtil.assertLanca(DadoInvalidoException.class, () -> criar(titulo, ano, precoBase));
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(ConstrutorProvider.AnoInvalido.class)
        @DisplayName("4. Deve lançar DadoInvalidoException para ano menor que 1900")
        void test4(String titulo, Integer ano, Double precoBase) {
            ExceptionUtil.assertLanca(DadoInvalidoException.class, () -> criar(titulo, ano, precoBase));
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(ConstrutorProvider.PrecoBaseInvalido.class)
        @DisplayName("5. Deve lançar DadoInvalidoException para preço base negativo")
        void test5(String titulo, Integer ano, Double precoBase) {
            ExceptionUtil.assertLanca(DadoInvalidoException.class, () -> criar(titulo, ano, precoBase));
        }
    }

    @Nested
    @DisplayName("Item 3. Método - calcularValorReposicao")
    class ValorReposicaoTest {

        static void assertValor(Object item, Double esperado) throws ReflectiveOperationException {
            assertEquals(esperado, (Double) EncapsulamentoUtil.publico(Item.class.getDeclaredMethod("calcularValorReposicao")).invoke(item), 0.01,
                  "Valor de reposição incorreto");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(ValorReposicaoProvider.Comum.class)
        @DisplayName("1. Item a partir de 1950 deve custar 3 vezes o preço final")
        void test1(Object item, Double esperado) throws ReflectiveOperationException {
            assertValor(item, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(ValorReposicaoProvider.Raro.class)
        @DisplayName("2. Item anterior a 1950 deve custar 5 vezes o preço final")
        void test2(Object item, Double esperado) throws ReflectiveOperationException {
            assertValor(item, esperado);
        }
    }
}
