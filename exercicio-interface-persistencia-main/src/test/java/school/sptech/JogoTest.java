package school.sptech;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.factory.ProdutoFactory;
import school.sptech.provider.jogo.CalcularComissaoProvider;
import school.sptech.provider.jogo.ConstructorProvider;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ExceptionUtil;
import school.sptech.util.ProdutoUtil;

@DisplayName("Jogo")
public class JogoTest {

    static Object criar(String nome, String desenvolvedora, Categoria categoria, Double preco,
          Integer qtdVendida) throws ReflectiveOperationException {
        Constructor<Jogo> construtor;
        try {
            construtor = Jogo.class.getDeclaredConstructor(String.class, String.class,
                  Categoria.class, Double.class, Integer.class);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(
                  "Deve possuir um construtor com os parâmetros (String, String, Categoria, Double, Integer)");
        }
        return construtor.newInstance(nome, desenvolvedora, categoria, preco, qtdVendida);
    }

    @Nested
    @DisplayName("Jogo 1. Herança")
    class HerancaTest {

        @Test
        @DisplayName("1. Deve herdar de Produto")
        void test1() {
            assertEquals(Produto.class, Jogo.class.getSuperclass(), "Jogo deve herdar de Produto");
        }

        @Test
        @DisplayName("2. Não deve declarar atributos próprios")
        void test2() {
            assertEquals(0, Jogo.class.getDeclaredFields().length,
                  "Jogo não deve declarar atributos: todos ficam em Produto");
        }
    }

    @Nested
    @DisplayName("Jogo 2. Construtor")
    class ConstrutorTest {

        @Test
        @DisplayName("1. Construtor deve inicializar os atributos corretamente")
        void test1() throws ReflectiveOperationException {
            Categoria rpg = EnumConstantMapping.getEnumConstant(Categoria.class, "RPG");

            Object jogo = criar("Reino Perdido", "Pixel Forge", rpg, 199.90, 1200);

            assertEquals("Jogo|Reino Perdido|Pixel Forge|RPG|199.9|1200", ProdutoUtil.descrever(jogo),
                  "O construtor deve inicializar nome, desenvolvedora, categoria, preco e qtdVendida");
        }

        @ParameterizedTest(name = "{index}. {6}")
        @ArgumentsSource(ConstructorProvider.class)
        @DisplayName("2. Deve validar os dados do jogo no construtor")
        void test2(String nome, String desenvolvedora, Categoria categoria, Double preco,
              Integer qtdVendida, Class<? extends Exception> excecao, String cenario) {
            if (excecao == null) {
                ExceptionUtil.assertNaoLanca(
                      () -> criar(nome, desenvolvedora, categoria, preco, qtdVendida));
                return;
            }

            ExceptionUtil.assertLanca(excecao,
                  () -> criar(nome, desenvolvedora, categoria, preco, qtdVendida));
        }
    }

    @Nested
    @DisplayName("Jogo 3. Método - calcularComissao")
    class CalcularComissaoTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(CalcularComissaoProvider.class)
        @DisplayName("Deve retornar 30% do faturamento")
        void test1(Object jogo, Double expected, String cenario) throws ReflectiveOperationException {
            Method metodo = Jogo.class.getDeclaredMethod("calcularComissao");

            Double resposta = (Double) metodo.invoke(jogo);

            assertEquals(expected, resposta, 0.01, "A comissão do jogo deve ser 30% do faturamento");
        }
    }

    @Nested
    @DisplayName("Jogo 4. Método - getTipo")
    class GetTipoTest {

        @Test
        @DisplayName("Deve retornar \"JOGO\"")
        void test1() throws ReflectiveOperationException {
            Method metodo = Jogo.class.getDeclaredMethod("getTipo");
            Object jogo = ProdutoFactory.jogo("Turbo Mania", "Velozes Studio", "CORRIDA", 89.90, 3000);

            assertEquals("JOGO", metodo.invoke(jogo), "getTipo de Jogo deve retornar \"JOGO\"");
        }
    }
}
