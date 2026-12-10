package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.provider.produto.CalcularFaturamentoProvider;

@DisplayName("Produto")
public class ProdutoTest {

    @Nested
    @DisplayName("Produto 1. Classe abstrata")
    class AbstrataTest {

        @Test
        @DisplayName("1. Deve ser uma classe abstrata")
        void test1() {
            assertTrue(Modifier.isAbstract(Produto.class.getModifiers()),
                  "Produto deve ser uma classe abstrata");
        }
    }

    @Nested
    @DisplayName("Produto 2. Atributos")
    class AtributosTest {

        @Test
        @DisplayName("1. Validar Atributos")
        void test1() {
            Class<Produto> clazz = Produto.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("nome"),
                        "Deve possuir o atributo nome"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("desenvolvedora"),
                        "Deve possuir o atributo desenvolvedora"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("categoria"),
                        "Deve possuir o atributo categoria"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("preco"),
                        "Deve possuir o atributo preco"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("qtdVendida"),
                        "Deve possuir o atributo qtdVendida")
            );
        }
    }

    @Nested
    @DisplayName("Produto 3. Métodos")
    class MetodosTest {

        @Test
        @DisplayName("1. Validar Métodos")
        void test1() {
            Class<Produto> clazz = Produto.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("calcularFaturamento"),
                        "Deve possuir o método calcularFaturamento"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("calcularComissao"),
                        "Deve possuir o método calcularComissao"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("getTipo"),
                        "Deve possuir o método getTipo")
            );
        }

        @Test
        @DisplayName("2. calcularComissao e getTipo devem ser abstratos")
        void test2() {
            assertAll(
                  () -> assertTrue(Modifier.isAbstract(
                              Produto.class.getDeclaredMethod("calcularComissao").getModifiers()),
                        "O método calcularComissao deve ser abstrato"),
                  () -> assertTrue(Modifier.isAbstract(
                              Produto.class.getDeclaredMethod("getTipo").getModifiers()),
                        "O método getTipo deve ser abstrato")
            );
        }

        @Test
        @DisplayName("3. calcularFaturamento não deve ser abstrato")
        void test3() throws ReflectiveOperationException {
            Method metodo = Produto.class.getDeclaredMethod("calcularFaturamento");

            assertFalse(Modifier.isAbstract(metodo.getModifiers()),
                  "O método calcularFaturamento deve ser implementado na classe Produto");
        }
    }

    @Nested
    @DisplayName("Produto 4. Encapsulamento")
    class EncapsulamentoTest {

        @Test
        @DisplayName("1. Atributos Privados")
        void test1() {
            Field[] campos = Produto.class.getDeclaredFields();

            Stream<Executable> validacoes = Arrays.stream(campos)
                  .map((campo) -> () -> assertTrue(Modifier.isPrivate(campo.getModifiers()),
                        String.format("%s deve ser privado", campo.getName())));

            assertAll(validacoes);
        }

        @Test
        @DisplayName("2. Atributos devem possuir apenas getters")
        void test2() {
            Class<Produto> clazz = Produto.class;
            Field[] campos = clazz.getDeclaredFields();

            Stream<Executable> validacoesGetter = Arrays.stream(campos)
                  .map((campo) -> () -> {
                      String getName = String.format("get%s",
                            StringUtils.capitalize(campo.getName()));
                      assertDoesNotThrow(() -> {
                          Method getter = clazz.getDeclaredMethod(getName);
                          assertTrue(Modifier.isPublic(getter.getModifiers()),
                                String.format("Getter %s deve ser público", getName));
                      }, String.format("Deve possuir o getter %s", getName));
                  });

            Stream<Executable> validacoesSetter = Arrays.stream(campos)
                  .map(campo -> () -> {
                      String setName = String.format("set%s",
                            StringUtils.capitalize(campo.getName()));
                      assertThrows(NoSuchMethodException.class,
                            () -> clazz.getDeclaredMethod(setName, campo.getType()),
                            String.format("%s não deve possuir setter", campo.getName()));
                  });

            assertAll(Stream.concat(validacoesGetter, validacoesSetter));
        }

        @Test
        @DisplayName("3. Deve possuir o construtor com todos os atributos")
        void test3() {
            assertDoesNotThrow(() -> Produto.class.getDeclaredConstructor(String.class, String.class,
                        Categoria.class, Double.class, Integer.class),
                  "Produto deve possuir o construtor (String nome, String desenvolvedora, Categoria categoria, Double preco, Integer qtdVendida)");
        }
    }

    @Nested
    @DisplayName("Produto 5. Método - calcularFaturamento")
    class CalcularFaturamentoTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(CalcularFaturamentoProvider.class)
        @DisplayName("Deve retornar preço x quantidade vendida")
        void test1(Object produto, Double expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Produto.class.getDeclaredMethod("calcularFaturamento");

            Double resposta = (Double) metodo.invoke(produto);

            assertEquals(expected, resposta, 0.01, "O faturamento deve ser preço x quantidade vendida");
        }
    }
}
