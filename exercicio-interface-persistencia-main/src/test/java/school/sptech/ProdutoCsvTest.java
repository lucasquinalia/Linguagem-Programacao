package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.exceptions.PersistenciaException;
import school.sptech.persistencia.ProdutoCsv;
import school.sptech.persistencia.ProdutoPersistencia;
import school.sptech.provider.ProdutosFixture;
import school.sptech.provider.csv.ListarProvider;
import school.sptech.provider.csv.SalvarProvider;
import school.sptech.util.ExceptionUtil;
import school.sptech.util.ProdutoUtil;

@DisplayName("ProdutoCsv")
public class ProdutoCsvTest {

    static List<String> lerLinhas(Path arquivo) throws IOException {
        return Files.readAllLines(arquivo, StandardCharsets.UTF_8).stream()
              .filter(linha -> !linha.isBlank())
              .toList();
    }

    @Nested
    @DisplayName("ProdutoCsv 1. Estrutura")
    class EstruturaTest {

        @Test
        @DisplayName("1. Deve implementar ProdutoPersistencia")
        void test1() {
            assertTrue(ProdutoPersistencia.class.isAssignableFrom(ProdutoCsv.class),
                  "ProdutoCsv deve implementar a interface ProdutoPersistencia");
        }

        @Test
        @DisplayName("2. Validar Métodos")
        void test2() {
            Class<ProdutoCsv> clazz = ProdutoCsv.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("salvar", Produto.class),
                        "Deve possuir o método salvar(Produto)"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("listar"),
                        "Deve possuir o método listar()")
            );
        }
    }

    @Nested
    @DisplayName("ProdutoCsv 2. Método - listar")
    class ListarTest {

        @TempDir
        Path pasta;

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(ListarProvider.class)
        @DisplayName("1. Deve ler os produtos do arquivo")
        void test1(String cenario, String conteudo, List<String> expected) throws Exception {
            Method metodo = ProdutoCsv.class.getDeclaredMethod("listar");
            Path arquivo = pasta.resolve("produtos.csv");
            Files.writeString(arquivo, conteudo, StandardCharsets.UTF_8);

            List<?> resposta = (List<?>) metodo.invoke(new ProdutoCsv(arquivo.toString()));

            assertIterableEquals(expected, ProdutoUtil.descrever(resposta),
                  "[" + cenario + "] listar deve ler os produtos, ignorando o cabeçalho e linhas em branco, criando Jogo ou Dlc conforme o tipo");
        }

        @Test
        @DisplayName("2. Arquivo inexistente deve retornar lista vazia")
        void test2() throws Exception {
            Method metodo = ProdutoCsv.class.getDeclaredMethod("listar");
            ProdutoCsv csv = new ProdutoCsv(pasta.resolve("nao-existe.csv").toString());

            Object resposta = assertDoesNotThrow(() -> metodo.invoke(csv),
                  "listar não deve lançar exceção quando o arquivo não existe");

            assertAll(
                  () -> assertNotNull(resposta,
                        "listar deve retornar uma lista vazia quando o arquivo não existe"),
                  () -> assertTrue(((List<?>) resposta).isEmpty(),
                        "listar deve retornar uma lista vazia quando o arquivo não existe")
            );
        }
    }

    @Nested
    @DisplayName("ProdutoCsv 3. Método - salvar")
    class SalvarTest {

        @TempDir
        Path pasta;

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(SalvarProvider.class)
        @DisplayName("1. Deve gravar o cabeçalho (só uma vez) e acrescentar um produto por linha")
        void test1(String cenario, String conteudoInicial, List<?> produtos, List<String> expected)
              throws Exception {
            Method metodo = ProdutoCsv.class.getDeclaredMethod("salvar", Produto.class);
            Path arquivo = pasta.resolve("produtos.csv");
            if (conteudoInicial != null) {
                Files.writeString(arquivo, conteudoInicial, StandardCharsets.UTF_8);
            }
            ProdutoCsv csv = new ProdutoCsv(arquivo.toString());

            for (Object produto : produtos) {
                metodo.invoke(csv, produto);
            }

            assertIterableEquals(expected, lerLinhas(arquivo),
                  "[" + cenario + "] salvar deve gravar o cabeçalho apenas se o arquivo não existir e acrescentar o produto ao final");
        }
    }

    @Nested
    @DisplayName("ProdutoCsv 4. Salvar e listar")
    class IdaEVoltaTest {

        @TempDir
        Path pasta;

        @Test
        @DisplayName("Produtos salvos devem ser listados com os mesmos dados")
        void test1() throws Exception {
            Method salvar = ProdutoCsv.class.getDeclaredMethod("salvar", Produto.class);
            Method listar = ProdutoCsv.class.getDeclaredMethod("listar");
            ProdutoCsv csv = new ProdutoCsv(pasta.resolve("ida-e-volta.csv").toString());

            for (Object produto : ProdutosFixture.todos()) {
                salvar.invoke(csv, produto);
            }
            List<?> resposta = (List<?>) listar.invoke(csv);

            assertIterableEquals(ProdutosFixture.descricaoTodos(), ProdutoUtil.descrever(resposta),
                  "Os produtos gravados por salvar devem ser lidos de volta por listar");
        }
    }

    @Nested
    @DisplayName("ProdutoCsv 5. PersistenciaException")
    class PersistenciaExceptionTest {

        @TempDir
        Path pasta;

        @Test
        @DisplayName("1. salvar deve lançar PersistenciaException quando não conseguir gravar")
        void test1() throws Exception {
            Method metodo = ProdutoCsv.class.getDeclaredMethod("salvar", Produto.class);
            // o caminho aponta para uma pasta, então não é possível gravar nele
            ProdutoCsv csv = new ProdutoCsv(pasta.toString());
            Object produto = ProdutosFixture.reinoPerdido();

            ExceptionUtil.assertLanca(PersistenciaException.class, () -> metodo.invoke(csv, produto));
        }

        @Test
        @DisplayName("2. listar deve lançar PersistenciaException quando não conseguir ler")
        void test2() throws Exception {
            Method metodo = ProdutoCsv.class.getDeclaredMethod("listar");
            // o caminho aponta para uma pasta (existe, mas não é um arquivo que possa ser lido)
            ProdutoCsv csv = new ProdutoCsv(pasta.toString());

            ExceptionUtil.assertLanca(PersistenciaException.class, () -> metodo.invoke(csv));
        }
    }
}
