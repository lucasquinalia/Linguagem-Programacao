package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import school.sptech.exception.EmprestavelIndisponivelException;
import school.sptech.util.EncapsulamentoUtil;

@DisplayName("Emprestavel")
public class EmprestavelTest {

    @Nested
    @DisplayName("Emprestavel 1. Interface")
    class InterfaceTest {

        @Test
        @DisplayName("1. Deve ser uma interface")
        void test1() {
            assertTrue(Emprestavel.class.isInterface(), "Emprestavel deve ser uma interface");
        }

        @Test
        @DisplayName("2. Deve possuir os métodos com os retornos corretos")
        void test2() {
            Class<Emprestavel> clazz = Emprestavel.class;

            assertAll(
                  () -> EncapsulamentoUtil.assertRetorno(clazz, String.class, "getTitulo"),
                  () -> EncapsulamentoUtil.assertRetorno(clazz, Integer.class, "getTotalEmprestimos"),
                  () -> EncapsulamentoUtil.assertRetorno(clazz, Boolean.class, "estaEmprestado"),
                  () -> EncapsulamentoUtil.assertRetorno(clazz, void.class, "emprestar")
            );
        }

        @Test
        @DisplayName("3. emprestar deve declarar que lança EmprestavelIndisponivelException")
        void test3() {
            assertDoesNotThrow(() -> {
                Class<?>[] excecoes = Emprestavel.class.getDeclaredMethod("emprestar").getExceptionTypes();
                assertTrue(Arrays.asList(excecoes).contains(EmprestavelIndisponivelException.class),
                      "emprestar deve ter 'throws EmprestavelIndisponivelException' na assinatura");
            }, "Emprestavel deve possuir o método emprestar");
        }
    }
}
