package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import school.sptech.persistencia.ProdutoPersistencia;

@DisplayName("ProdutoPersistencia")
public class ProdutoPersistenciaTest {

    @Nested
    @DisplayName("ProdutoPersistencia 1. Interface")
    class InterfaceTest {

        @Test
        @DisplayName("1. Deve ser uma interface")
        void test1() {
            assertTrue(ProdutoPersistencia.class.isInterface(),
                  "ProdutoPersistencia deve ser uma interface");
        }
    }

    @Nested
    @DisplayName("ProdutoPersistencia 2. Métodos")
    class MetodosTest {

        @Test
        @DisplayName("1. Validar Métodos")
        void test1() {
            Class<ProdutoPersistencia> clazz = ProdutoPersistencia.class;

            assertAll(
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("salvar", Produto.class),
                        "Deve possuir o método salvar(Produto)"),
                  () -> assertDoesNotThrow(() -> clazz.getDeclaredMethod("listar"),
                        "Deve possuir o método listar()")
            );
        }

        @Test
        @DisplayName("2. Os métodos devem ser abstratos e com o retorno correto")
        void test2() {
            Class<ProdutoPersistencia> clazz = ProdutoPersistencia.class;

            assertAll(
                  () -> assertTrue(Modifier.isAbstract(
                              clazz.getDeclaredMethod("salvar", Produto.class).getModifiers()),
                        "O método salvar deve ser abstrato"),
                  () -> assertTrue(Modifier.isAbstract(
                              clazz.getDeclaredMethod("listar").getModifiers()),
                        "O método listar deve ser abstrato"),
                  () -> assertEquals(void.class,
                        clazz.getDeclaredMethod("salvar", Produto.class).getReturnType(),
                        "O método salvar deve ser void"),
                  () -> assertEquals(List.class, clazz.getDeclaredMethod("listar").getReturnType(),
                        "O método listar deve retornar uma List")
            );
        }
    }
}
