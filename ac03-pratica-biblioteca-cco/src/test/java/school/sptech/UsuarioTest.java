package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import school.sptech.factory.ItemFactory;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.provider.usuario.EmprestimosProvider;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;

@DisplayName("Usuario")
public class UsuarioTest {

    @Nested
    @DisplayName("Usuario 1. Encapsulamento e Construtor")
    class EstruturaTest {

        @Test
        @DisplayName("1. Atributos privados e apenas getters")
        void test1() {
            assertAll(
                  () -> EncapsulamentoUtil.assertPossuiAtributos(Usuario.class, "nome", "itensEmprestados"),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Usuario.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Usuario.class)
            );
        }

        @Test
        @DisplayName("3. A lista itensEmprestados deve ser final")
        void test3() {
            EncapsulamentoUtil.assertFinal(Usuario.class, "itensEmprestados");
        }

        @Test
        @DisplayName("2. Construtor deve inicializar o nome e a lista vazia")
        void test2() throws ReflectiveOperationException {
            Object usuario;
            try {
                usuario = EncapsulamentoUtil.publico(Usuario.class.getDeclaredConstructor(String.class)).newInstance("Ana");
            } catch (NoSuchMethodException e) {
                throw new AssertionError("Usuario deve possuir o construtor (String nome)");
            }

            assertAll(
                  () -> assertEquals("Ana", CampoUtil.campo(usuario, "nome"), "nome incorreto"),
                  () -> assertIterableEquals(List.of(), (List<?>) CampoUtil.campo(usuario, "itensEmprestados"),
                        "itensEmprestados deve começar vazia")
            );
        }

        @Test
        @DisplayName("4. Os getters devem retornar os valores dos atributos")
        void testGetters() throws ReflectiveOperationException {
            EncapsulamentoUtil.assertGettersRetornamAtributos(
                  school.sptech.factory.UsuarioFactory.build("Ana", java.util.List.of(ItemFactory.livro("Duna", 10.0, "FICCAO"))));
        }
    }

    @Nested
    @DisplayName("Usuario 2. Método - adicionarEmprestimo")
    class EmprestimosTest {

        static void executar(Object usuario, String metodo, Object item, List<?> esperado)
              throws ReflectiveOperationException {
            EncapsulamentoUtil.publico(Usuario.class.getDeclaredMethod(metodo, Emprestavel.class)).invoke(usuario, item);

            assertIterableEquals(esperado, (List<?>) CampoUtil.campo(usuario, "itensEmprestados"),
                  "Lista de itens emprestados incorreta após " + metodo);
        }

        @ParameterizedTest(name = "{index}. {argumentSetName}")
        @ArgumentsSource(EmprestimosProvider.Adicionar.class)
        @DisplayName("1. adicionarEmprestimo deve adicionar o item no final da lista")
        void test1(Object usuario, Object item, List<?> esperado) throws ReflectiveOperationException {
            executar(usuario, "adicionarEmprestimo", item, esperado);
        }
    }
}
