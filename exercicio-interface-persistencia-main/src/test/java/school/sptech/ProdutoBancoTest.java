package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.github.database.rider.core.api.configuration.DBUnit;
import com.github.database.rider.core.api.dataset.DataSet;
import com.github.database.rider.junit5.api.DBRider;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.jdbc.core.JdbcTemplate;
import school.sptech.persistencia.ProdutoBanco;
import school.sptech.persistencia.ProdutoPersistencia;
import school.sptech.provider.ProdutosFixture;
import school.sptech.provider.banco.SalvarProvider;
import school.sptech.util.ProdutoUtil;

@DisplayName("ProdutoBanco")
@DBRider
@DBUnit(cacheConnection = false, alwaysCleanAfter = true, raiseExceptionOnCleanUp = true, user = "sa",
      password = "", url = "jdbc:h2:mem:db_loja", schema = "PUBLIC")
@DataSet(value = "datasets/input/produtos.json", executeScriptsBefore = "schema.sql")
public class ProdutoBancoTest {

    static final List<String> LINHAS_DATASET = List.of(
          "JOGO|Reino Perdido|Pixel Forge|RPG|199.90|1200|null",
          "DLC|Reino Perdido: Ilhas do Norte|Pixel Forge|RPG|49.90|800|Reino Perdido",
          "JOGO|Turbo Mania|Velozes Studio|CORRIDA|89.90|3000|null",
          "JOGO|Gol de Placa|Bola Games|ESPORTE|149.90|2500|null",
          "DLC|Turbo Mania: Pistas Noturnas|Velozes Studio|CORRIDA|29.90|1500|Turbo Mania",
          "JOGO|Império de Areia|Pixel Forge|ESTRATEGIA|0.00|10000|null");

    ConexaoBanco conexaoBanco;

    @BeforeEach
    void setup() {
        conexaoBanco = new ConexaoBanco();
    }

    @AfterEach
    void finish() throws SQLException {
        conexaoBanco.getBasicDataSource().close();
    }

    /**
     * Lê as linhas da tabela produto diretamente, sem passar pelo código do aluno.
     */
    static List<String> linhasDaTabela(JdbcTemplate template) {
        return template.query("SELECT * FROM produto ORDER BY id", (rs, i) -> String.format(
              "%s|%s|%s|%s|%s|%s|%s",
              rs.getString("tipo"),
              rs.getString("nome"),
              rs.getString("desenvolvedora"),
              rs.getString("categoria"),
              rs.getBigDecimal("preco").toPlainString(),
              rs.getInt("qtd_vendida"),
              rs.getString("jogo_base")));
    }

    @Nested
    @DisplayName("ProdutoBanco 1. Estrutura")
    class EstruturaTest {

        @Test
        @DisplayName("1. Deve implementar ProdutoPersistencia")
        void test1() {
            assertTrue(ProdutoPersistencia.class.isAssignableFrom(ProdutoBanco.class),
                  "ProdutoBanco deve implementar a interface ProdutoPersistencia");
        }

        @Test
        @DisplayName("2. Validar Métodos")
        void test2() {
            Class<ProdutoBanco> clazz = ProdutoBanco.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("salvar", Produto.class),
                        "Deve possuir o método salvar(Produto)"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("listar"),
                        "Deve possuir o método listar()")
            );
        }
    }

    @Nested
    @DisplayName("ProdutoBanco 2. Método - listar")
    class ListarTest {

        @Test
        @DisplayName("Cenário 1 - 6 registros (jogos e DLCs)")
        void test1() throws ReflectiveOperationException {
            Method metodo = ProdutoBanco.class.getDeclaredMethod("listar");
            ProdutoBanco banco = new ProdutoBanco(conexaoBanco.getJdbcTemplate());

            List<?> resposta = (List<?>) metodo.invoke(banco);

            assertIterableEquals(ProdutosFixture.descricaoTodos(), ProdutoUtil.descrever(resposta),
                  "listar deve retornar todos os produtos, na ordem do id, criando Jogo ou Dlc conforme a coluna tipo");
        }

        @Test
        @DisplayName("Cenário 2 - 0 registros")
        @DataSet(value = "datasets/input/empty-produtos.json", executeScriptsBefore = "schema.sql")
        void test2() throws ReflectiveOperationException {
            Method metodo = ProdutoBanco.class.getDeclaredMethod("listar");
            ProdutoBanco banco = new ProdutoBanco(conexaoBanco.getJdbcTemplate());

            List<?> resposta = (List<?>) metodo.invoke(banco);

            assertIterableEquals(List.of(), resposta, "listar deve retornar uma lista vazia");
        }
    }

    @Nested
    @DisplayName("ProdutoBanco 3. Método - salvar")
    class SalvarTest {

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(SalvarProvider.class)
        @DisplayName("1. Deve inserir o produto no banco vazio")
        @DataSet(value = "datasets/input/empty-produtos.json", executeScriptsBefore = "schema.sql")
        void test1(String cenario, Object produto, String linhaEsperada)
              throws ReflectiveOperationException {
            Method metodo = ProdutoBanco.class.getDeclaredMethod("salvar", Produto.class);
            JdbcTemplate template = conexaoBanco.getJdbcTemplate();
            ProdutoBanco banco = new ProdutoBanco(template);

            metodo.invoke(banco, produto);

            assertIterableEquals(List.of(linhaEsperada), linhasDaTabela(template),
                  "salvar deve inserir uma linha com tipo, nome, desenvolvedora, categoria, preco, qtd_vendida e jogo_base");
        }

        @ParameterizedTest(name = "{index}. {0}")
        @ArgumentsSource(SalvarProvider.class)
        @DisplayName("2. Deve inserir o produto mantendo os registros existentes")
        void test2(String cenario, Object produto, String linhaEsperada)
              throws ReflectiveOperationException {
            Method metodo = ProdutoBanco.class.getDeclaredMethod("salvar", Produto.class);
            JdbcTemplate template = conexaoBanco.getJdbcTemplate();
            template.execute("ALTER TABLE produto ALTER COLUMN id RESTART WITH 7");
            ProdutoBanco banco = new ProdutoBanco(template);

            metodo.invoke(banco, produto);

            List<String> esperado = new ArrayList<>(LINHAS_DATASET);
            esperado.add(linhaEsperada);

            assertIterableEquals(esperado, linhasDaTabela(template),
                  "salvar deve inserir o novo produto ao final, sem alterar os registros existentes");
        }
    }

    @Nested
    @DisplayName("ProdutoBanco 4. Salvar e listar")
    class IdaEVoltaTest {

        @Test
        @DisplayName("Produtos salvos devem ser listados com os mesmos dados")
        @DataSet(value = "datasets/input/empty-produtos.json", executeScriptsBefore = "schema.sql")
        void test1() throws ReflectiveOperationException {
            Method salvar = ProdutoBanco.class.getDeclaredMethod("salvar", Produto.class);
            Method listar = ProdutoBanco.class.getDeclaredMethod("listar");
            ProdutoBanco banco = new ProdutoBanco(conexaoBanco.getJdbcTemplate());

            for (Object produto : ProdutosFixture.todos()) {
                salvar.invoke(banco, produto);
            }
            List<?> resposta = (List<?>) listar.invoke(banco);

            assertIterableEquals(ProdutosFixture.descricaoTodos(), ProdutoUtil.descrever(resposta),
                  "Os produtos gravados por salvar devem ser lidos de volta por listar");
        }
    }
}
