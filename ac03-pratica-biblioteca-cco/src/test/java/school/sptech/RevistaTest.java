package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.DisplayName;
import school.sptech.factory.ItemFactory;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.provider.revista.CalcularPrecoFinalProvider;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;

@DisplayName("Revista")
public class RevistaTest {

    @Nested
    @DisplayName("Revista 1. Herança, Construtor e Encapsulamento")
    class EstruturaTest {

        @Test
        @DisplayName("1. Deve herdar de Item e não implementar Emprestavel")
        void test1() {
            assertAll(
                  () -> assertEquals(Item.class, Revista.class.getSuperclass(), "Revista deve herdar de Item"),
                  () -> assertFalse(Emprestavel.class.isAssignableFrom(Revista.class),
                        "Revista não pode implementar Emprestavel")
            );
        }

        @Test
        @DisplayName("2. Atributos privados e apenas getters")
        void test2() {
            assertAll(
                  () -> EncapsulamentoUtil.assertPossuiAtributos(Revista.class, "edicao"),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Revista.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Revista.class)
            );
        }

        @Test
        @DisplayName("3. Construtor deve inicializar os atributos")
        void test3() throws ReflectiveOperationException {
            Object revista;
            try {
                revista = EncapsulamentoUtil.publico(Revista.class.getDeclaredConstructor(String.class, Integer.class, Double.class, Integer.class))
                      .newInstance("Revista Galileu", 2020, 30.0, 301);
            } catch (NoSuchMethodException e) {
                throw new AssertionError("Revista deve possuir o construtor (String, Integer, Double, Integer)");
            }

            assertAll(
                  () -> assertEquals("Revista Galileu", CampoUtil.campo(revista, "titulo"), "titulo incorreto"),
                  () -> assertEquals(2020, CampoUtil.campo(revista, "ano"), "ano incorreto"),
                  () -> assertEquals(30.0, CampoUtil.campo(revista, "precoBase"), "precoBase incorreto"),
                  () -> assertEquals(301, CampoUtil.campo(revista, "edicao"), "edicao incorreta")
            );
        }

        @Test
        @DisplayName("4. Os getters devem retornar os valores dos atributos")
        void testGetters() throws ReflectiveOperationException {
            EncapsulamentoUtil.assertGettersRetornamAtributos(ItemFactory.revista("Revista Galileu", 2020, 30.0, 301));
        }
    }

    @Nested
    @DisplayName("Revista 2. Método - calcularPrecoFinal")
    class CalcularPrecoFinalTest {

        static void assertPreco(Object revista, Double esperado) throws ReflectiveOperationException {
            Double resposta = (Double) EncapsulamentoUtil.publico(Revista.class.getDeclaredMethod("calcularPrecoFinal")).invoke(revista);

            assertEquals(esperado, resposta, 0.01, "Preço final incorreto");
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.Comum.class)
        @DisplayName("1. Revista comum deve custar o preço base")
        void test1(Object revista, Double esperado) throws ReflectiveOperationException {
            assertPreco(revista, esperado);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(CalcularPrecoFinalProvider.Comemorativa.class)
        @DisplayName("2. Edição comemorativa (múltipla de 100) deve custar 20% a mais que o preço base")
        void test2(Object revista, Double esperado) throws ReflectiveOperationException {
            assertPreco(revista, esperado);
        }
    }
}
