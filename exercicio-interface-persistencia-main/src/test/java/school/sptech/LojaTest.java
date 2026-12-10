package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.exceptions.ProdutoInvalidoException;
import school.sptech.exceptions.ProdutoNaoEncontradoException;
import school.sptech.factory.LojaFactory;
import school.sptech.factory.PersistenciaFake;
import school.sptech.persistencia.ProdutoCsv;
import school.sptech.persistencia.ProdutoPersistencia;
import school.sptech.provider.ProdutosFixture;
import school.sptech.provider.loja.BuscarPorNomeProvider;
import school.sptech.provider.loja.GetDesenvolvedoraMaisRentavelProvider;
import school.sptech.provider.loja.GetFaturamentoFranquiaInvalidoProvider;
import school.sptech.provider.loja.GetFaturamentoFranquiaProvider;
import school.sptech.provider.loja.GetFaturamentoTotalProvider;
import school.sptech.provider.loja.GetProdutosPorCategoriaProvider;
import school.sptech.provider.loja.GetTotalComissoesProvider;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ExceptionUtil;
import school.sptech.util.ObjectFieldMapping;
import school.sptech.util.ProdutoUtil;

@DisplayName("Loja")
public class LojaTest {

    static Object lojaCom(List<?> produtos) throws ReflectiveOperationException {
        return LojaFactory.build("Loja", PersistenciaFake.build(produtos));
    }

    @Nested
    @DisplayName("Loja 1. Atributos")
    class AtributosTest {

        @Test
        @DisplayName("1. Validar Atributos")
        void test1() {
            Class<Loja> clazz = Loja.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("nome"),
                        "Deve possuir o atributo nome"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredField("persistencia"),
                        "Deve possuir o atributo persistencia")
            );
        }

        @Test
        @DisplayName("2. persistencia deve ser do tipo da interface ProdutoPersistencia")
        void test2() throws ReflectiveOperationException {
            Field campo = Loja.class.getDeclaredField("persistencia");

            assertEquals(ProdutoPersistencia.class, campo.getType(),
                  "O atributo persistencia deve ser do tipo ProdutoPersistencia (a interface), e não de uma implementação");
        }
    }

    @Nested
    @DisplayName("Loja 2. Métodos")
    class MetodosTest {

        @Test
        @DisplayName("1. Validar Métodos")
        void test1() {
            Class<Loja> clazz = Loja.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("cadastrar", Produto.class),
                        "Deve possuir o método cadastrar"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("buscarPorNome", String.class),
                        "Deve possuir o método buscarPorNome"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("getFaturamentoTotal"),
                        "Deve possuir o método getFaturamentoTotal"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("getTotalComissoes"),
                        "Deve possuir o método getTotalComissoes"),
                  () -> assertDoesNotThrow(
                        () -> clazz.getDeclaredMethod("getProdutosPorCategoria", Categoria.class),
                        "Deve possuir o método getProdutosPorCategoria"),
                  () -> assertDoesNotThrow(
                        () -> clazz.getDeclaredMethod("getDesenvolvedoraMaisRentavel"),
                        "Deve possuir o método getDesenvolvedoraMaisRentavel"),
                  () -> assertDoesNotThrow(
                        () -> clazz.getDeclaredMethod("getFaturamentoFranquia", String.class),
                        "Deve possuir o método getFaturamentoFranquia")
            );
        }
    }

    @Nested
    @DisplayName("Loja 3. Encapsulamento")
    class EncapsulamentoTest {

        @Test
        @DisplayName("1. Atributos Privados")
        void test1() {
            Field[] campos = Loja.class.getDeclaredFields();

            Stream<Executable> validacoes = Arrays.stream(campos)
                  .map((campo) -> () -> assertTrue(Modifier.isPrivate(campo.getModifiers()),
                        String.format("%s deve ser privado", campo.getName())));

            assertAll(validacoes);
        }

        @Test
        @DisplayName("2. Métodos Públicos")
        void test2() {
            Class<Loja> clazz = Loja.class;
            List<Method> metodos = new ArrayList<>();

            try {
                metodos.add(clazz.getDeclaredMethod("cadastrar", Produto.class));
                metodos.add(clazz.getDeclaredMethod("buscarPorNome", String.class));
                metodos.add(clazz.getDeclaredMethod("getFaturamentoTotal"));
                metodos.add(clazz.getDeclaredMethod("getTotalComissoes"));
                metodos.add(clazz.getDeclaredMethod("getProdutosPorCategoria", Categoria.class));
                metodos.add(clazz.getDeclaredMethod("getDesenvolvedoraMaisRentavel"));
                metodos.add(clazz.getDeclaredMethod("getFaturamentoFranquia", String.class));
            } catch (ReflectiveOperationException ignored) {
            }

            Stream<Executable> validacoes = metodos.stream()
                  .map((metodo) -> () -> assertTrue(Modifier.isPublic(metodo.getModifiers()),
                        String.format("%s deve ser público", metodo.getName())));

            assertAll(validacoes);
        }

        @Test
        @DisplayName("3. Atributos devem possuir apenas getters")
        void test3() {
            Class<Loja> clazz = Loja.class;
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
        @DisplayName("4. Construtor deve inicializar os atributos corretamente")
        void test4() throws ReflectiveOperationException {
            assertDoesNotThrow(
                  () -> Loja.class.getDeclaredConstructor(String.class, ProdutoPersistencia.class),
                  "Construtor com parâmetros (String nome, ProdutoPersistencia persistencia) deve existir");

            Object persistencia = PersistenciaFake.build(List.of());
            Object loja = Loja.class.getDeclaredConstructor(String.class, ProdutoPersistencia.class)
                  .newInstance("SPTech Games", persistencia);

            ObjectFieldMapping<Loja> mapping = new ObjectFieldMapping<>(Loja.class);

            assertAll(
                  () -> assertEquals("SPTech Games", mapping.get("nome").get(loja),
                        "nome deve ser inicializado corretamente"),
                  () -> assertSame(persistencia, mapping.get("persistencia").get(loja),
                        "persistencia deve ser inicializada com o objeto recebido")
            );
        }
    }

    @Nested
    @DisplayName("Loja 4. Método - cadastrar")
    class CadastrarTest {

        @Test
        @DisplayName("1. Deve salvar o produto na persistência")
        void test1() throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("cadastrar", Produto.class);
            PersistenciaFake.Armazenamento armazenamento = new PersistenciaFake.Armazenamento(
                  List.of(ProdutosFixture.reinoPerdido()));
            Object loja = LojaFactory.build("Loja", PersistenciaFake.build(armazenamento));
            Object novo = ProdutosFixture.turboMania();

            metodo.invoke(loja, novo);

            assertIterableEquals(List.of(novo), armazenamento.getSalvos(),
                  "cadastrar deve chamar o salvar da persistência exatamente uma vez com o produto");
        }

        @Test
        @DisplayName("2. Nome repetido (ignorando maiúsculas/minúsculas) deve lançar ProdutoInvalidoException e não salvar")
        void test2() throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("cadastrar", Produto.class);
            PersistenciaFake.Armazenamento armazenamento = new PersistenciaFake.Armazenamento(
                  List.of(ProdutosFixture.reinoPerdido(), ProdutosFixture.turboMania()));
            Object loja = LojaFactory.build("Loja", PersistenciaFake.build(armazenamento));
            Object repetido = school.sptech.factory.ProdutoFactory.jogo("TURBO mania", "Outra",
                  "CORRIDA", 10.0, 1);

            ExceptionUtil.assertLanca(ProdutoInvalidoException.class,
                  () -> metodo.invoke(loja, repetido));
            assertIterableEquals(List.of(), armazenamento.getSalvos(),
                  "Um produto com nome repetido não deve ser salvo");
        }

        @Test
        @DisplayName("3. Produto nulo deve lançar ProdutoInvalidoException")
        void test3() throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("cadastrar", Produto.class);
            PersistenciaFake.Armazenamento armazenamento = new PersistenciaFake.Armazenamento(
                  List.of());
            Object loja = LojaFactory.build("Loja", PersistenciaFake.build(armazenamento));

            ExceptionUtil.assertLanca(ProdutoInvalidoException.class,
                  () -> metodo.invoke(loja, (Object) null));
            assertIterableEquals(List.of(), armazenamento.getSalvos(),
                  "Um produto nulo não deve ser salvo");
        }
    }

    @Nested
    @DisplayName("Loja 5. Método - buscarPorNome")
    class BuscarPorNomeTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(BuscarPorNomeProvider.class)
        @DisplayName("1. Deve retornar o produto com o nome informado")
        void test1(String cenario, List<?> produtos, String nome, Integer indiceEsperado)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("buscarPorNome", String.class);

            Object resposta = metodo.invoke(lojaCom(produtos), nome);

            assertSame(produtos.get(indiceEsperado), resposta,
                  "buscarPorNome deve retornar o produto com o nome informado");
        }

        @Test
        @DisplayName("2. Nome inexistente deve lançar ProdutoNaoEncontradoException")
        void test2() throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("buscarPorNome", String.class);
            Object loja = lojaCom(ProdutosFixture.todos());

            ExceptionUtil.assertLanca(ProdutoNaoEncontradoException.class,
                  () -> metodo.invoke(loja, "Jogo que não existe"));
        }

        @Test
        @DisplayName("3. Loja vazia deve lançar ProdutoNaoEncontradoException")
        void test3() throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("buscarPorNome", String.class);
            Object loja = lojaCom(List.of());

            ExceptionUtil.assertLanca(ProdutoNaoEncontradoException.class,
                  () -> metodo.invoke(loja, "Reino Perdido"));
        }
    }

    @Nested
    @DisplayName("Loja 6. Método - getFaturamentoTotal")
    class GetFaturamentoTotalTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(GetFaturamentoTotalProvider.class)
        @DisplayName("Deve somar o faturamento de todos os produtos")
        void test1(String cenario, List<?> produtos, Double expected)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("getFaturamentoTotal");

            Double resposta = (Double) metodo.invoke(lojaCom(produtos));

            assertEquals(expected, resposta, 0.01,
                  "getFaturamentoTotal deve somar o faturamento de todos os produtos");
        }
    }

    @Nested
    @DisplayName("Loja 7. Método - getTotalComissoes")
    class GetTotalComissoesTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(GetTotalComissoesProvider.class)
        @DisplayName("Deve somar a comissão de todos os produtos (30% jogos, 15% DLCs)")
        void test1(String cenario, List<?> produtos, Double expected)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("getTotalComissoes");

            Double resposta = (Double) metodo.invoke(lojaCom(produtos));

            assertEquals(expected, resposta, 0.01,
                  "getTotalComissoes deve somar calcularComissao() de todos os produtos");
        }
    }

    @Nested
    @DisplayName("Loja 8. Método - getProdutosPorCategoria")
    class GetProdutosPorCategoriaTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(GetProdutosPorCategoriaProvider.class)
        @DisplayName("Deve retornar os produtos da categoria, na ordem da persistência")
        void test1(String cenario, List<?> produtos, String categoria, List<String> expected)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("getProdutosPorCategoria", Categoria.class);
            Categoria categoriaEnum = EnumConstantMapping.getEnumConstant(Categoria.class, categoria);

            List<?> resposta = (List<?>) metodo.invoke(lojaCom(produtos), categoriaEnum);

            assertIterableEquals(expected, ProdutoUtil.descrever(resposta),
                  "getProdutosPorCategoria deve retornar apenas os produtos da categoria informada");
        }
    }

    @Nested
    @DisplayName("Loja 9. Método - getDesenvolvedoraMaisRentavel (Desafio)")
    class GetDesenvolvedoraMaisRentavelTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(GetDesenvolvedoraMaisRentavelProvider.class)
        @DisplayName("Deve retornar a desenvolvedora com a maior soma de faturamento")
        void test1(String cenario, List<?> produtos, String expected)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("getDesenvolvedoraMaisRentavel");

            Object resposta = metodo.invoke(lojaCom(produtos));

            assertEquals(expected, resposta,
                  "getDesenvolvedoraMaisRentavel deve somar o faturamento por desenvolvedora");
        }
    }

    @Nested
    @DisplayName("Loja 10. Método - getFaturamentoFranquia (Desafio)")
    class GetFaturamentoFranquiaTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(GetFaturamentoFranquiaProvider.class)
        @DisplayName("1. Deve somar o faturamento do jogo e das suas DLCs")
        void test1(String cenario, List<?> produtos, String nomeJogo, Double expected)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("getFaturamentoFranquia", String.class);

            Double resposta = (Double) metodo.invoke(lojaCom(produtos), nomeJogo);

            assertEquals(expected, resposta, 0.01,
                  "getFaturamentoFranquia deve somar o faturamento do jogo e das DLCs dele");
        }

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(GetFaturamentoFranquiaInvalidoProvider.class)
        @DisplayName("2. Deve lançar ProdutoNaoEncontradoException quando o jogo não existir")
        void test2(String cenario, List<?> produtos, String nomeJogo)
              throws ReflectiveOperationException {
            Method metodo = Loja.class.getDeclaredMethod("getFaturamentoFranquia", String.class);
            Object loja = lojaCom(produtos);

            ExceptionUtil.assertLanca(ProdutoNaoEncontradoException.class,
                  () -> metodo.invoke(loja, nomeJogo));
        }
    }

    @Nested
    @DisplayName("Loja 11. Integração com ProdutoCsv")
    class IntegracaoTest {

        @TempDir
        Path pasta;

        @Test
        @DisplayName("Os produtos cadastrados devem continuar disponíveis em uma nova Loja usando o mesmo arquivo")
        void test1() throws ReflectiveOperationException {
            Constructor<Loja> construtor = Loja.class.getDeclaredConstructor(String.class,
                  ProdutoPersistencia.class);
            Method cadastrar = Loja.class.getDeclaredMethod("cadastrar", Produto.class);
            Method buscarPorNome = Loja.class.getDeclaredMethod("buscarPorNome", String.class);
            Method getFaturamentoTotal = Loja.class.getDeclaredMethod("getFaturamentoTotal");
            String arquivo = pasta.resolve("loja.csv").toString();

            Object loja = construtor.newInstance("SPTech Games", new ProdutoCsv(arquivo));
            cadastrar.invoke(loja, ProdutosFixture.reinoPerdido());
            cadastrar.invoke(loja, ProdutosFixture.ilhasDoNorte());

            Object reaberta = construtor.newInstance("SPTech Games", new ProdutoCsv(arquivo));

            assertAll(
                  () -> assertEquals("Dlc|Reino Perdido: Ilhas do Norte|Pixel Forge|RPG|49.9|800|Reino Perdido",
                        ProdutoUtil.descrever(buscarPorNome.invoke(reaberta, "Reino Perdido: Ilhas do Norte")),
                        "A loja reaberta deve encontrar o produto gravado no arquivo"),
                  () -> assertEquals(279800.0, (Double) getFaturamentoTotal.invoke(reaberta), 0.01,
                        "A loja reaberta deve calcular o faturamento com os produtos do arquivo")
            );
        }
    }
}
