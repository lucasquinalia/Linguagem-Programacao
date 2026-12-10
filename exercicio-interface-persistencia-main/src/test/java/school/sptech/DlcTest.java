package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.factory.ProdutoFactory;
import school.sptech.provider.dlc.CalcularComissaoProvider;
import school.sptech.provider.dlc.ConstructorProvider;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ExceptionUtil;
import school.sptech.util.ProdutoUtil;

@DisplayName("Dlc")
public class DlcTest {

    static Object criar(String nome, String desenvolvedora, Categoria categoria, Double preco,
          Integer qtdVendida, String jogoBase) throws ReflectiveOperationException {
        Constructor<Dlc> construtor;
        try {
            construtor = Dlc.class.getDeclaredConstructor(String.class, String.class,
                  Categoria.class, Double.class, Integer.class, String.class);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(
                  "Deve possuir um construtor com os parâmetros (String, String, Categoria, Double, Integer, String)");
        }
        return construtor.newInstance(nome, desenvolvedora, categoria, preco, qtdVendida, jogoBase);
    }

    @Nested
    @DisplayName("Dlc 1. Herança e Atributos")
    class HerancaTest {

        @Test
        @DisplayName("1. Deve herdar de Produto")
        void test1() {
            assertEquals(Produto.class, Dlc.class.getSuperclass(), "Dlc deve herdar de Produto");
        }

        @Test
        @DisplayName("2. Deve possuir o atributo jogoBase")
        void test2() {
            assertDoesNotThrow(() -> Dlc.class.getDeclaredField("jogoBase"),
                  "Deve possuir o atributo jogoBase");
        }
    }

    @Nested
    @DisplayName("Dlc 2. Encapsulamento")
    class EncapsulamentoTest {

        @Test
        @DisplayName("1. jogoBase deve ser privado e possuir apenas getter")
        void test1() {
            assertAll(
                  () -> {
                      Field campo = Dlc.class.getDeclaredField("jogoBase");
                      assertTrue(Modifier.isPrivate(campo.getModifiers()), "jogoBase deve ser privado");
                  },
                  () -> {
                      Method getter = Dlc.class.getDeclaredMethod("getJogoBase");
                      assertTrue(Modifier.isPublic(getter.getModifiers()),
                            "Getter getJogoBase deve ser público");
                  },
                  () -> assertThrows(NoSuchMethodException.class,
                        () -> Dlc.class.getDeclaredMethod("setJogoBase", String.class),
                        "jogoBase não deve possuir setter")
            );
        }
    }

    @Nested
    @DisplayName("Dlc 3. Construtor")
    class ConstrutorTest {

        @Test
        @DisplayName("1. Construtor deve inicializar os atributos corretamente")
        void test1() throws ReflectiveOperationException {
            Categoria rpg = EnumConstantMapping.getEnumConstant(Categoria.class, "RPG");

            Object dlc = criar("Ilhas do Norte", "Pixel Forge", rpg, 49.90, 800, "Reino Perdido");

            assertEquals("Dlc|Ilhas do Norte|Pixel Forge|RPG|49.9|800|Reino Perdido",
                  ProdutoUtil.descrever(dlc),
                  "O construtor deve inicializar todos os atributos, inclusive jogoBase");
        }

        @ParameterizedTest(name = "{index}. {7}")
        @ArgumentsSource(ConstructorProvider.class)
        @DisplayName("2. Deve validar os dados da DLC no construtor")
        void test2(String nome, String desenvolvedora, Categoria categoria, Double preco,
              Integer qtdVendida, String jogoBase, Class<? extends Exception> excecao,
              String cenario) {
            if (excecao == null) {
                ExceptionUtil.assertNaoLanca(
                      () -> criar(nome, desenvolvedora, categoria, preco, qtdVendida, jogoBase));
                return;
            }

            ExceptionUtil.assertLanca(excecao,
                  () -> criar(nome, desenvolvedora, categoria, preco, qtdVendida, jogoBase));
        }
    }

    @Nested
    @DisplayName("Dlc 4. Método - calcularComissao")
    class CalcularComissaoTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(CalcularComissaoProvider.class)
        @DisplayName("Deve retornar 15% do faturamento")
        void test1(Object dlc, Double expected, String cenario) throws ReflectiveOperationException {
            Method metodo = Dlc.class.getDeclaredMethod("calcularComissao");

            Double resposta = (Double) metodo.invoke(dlc);

            assertEquals(expected, resposta, 0.01, "A comissão da DLC deve ser 15% do faturamento");
        }
    }

    @Nested
    @DisplayName("Dlc 5. Método - getTipo")
    class GetTipoTest {

        @Test
        @DisplayName("Deve retornar \"DLC\"")
        void test1() throws ReflectiveOperationException {
            Method metodo = Dlc.class.getDeclaredMethod("getTipo");
            Object dlc = ProdutoFactory.dlc("Pistas Noturnas", "Velozes Studio", "CORRIDA", 29.90,
                  1500, "Turbo Mania");

            assertEquals("DLC", metodo.invoke(dlc), "getTipo de Dlc deve retornar \"DLC\"");
        }
    }
}
