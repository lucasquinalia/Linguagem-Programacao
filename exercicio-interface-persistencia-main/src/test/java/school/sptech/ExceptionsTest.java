package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import school.sptech.exceptions.PersistenciaException;
import school.sptech.exceptions.ProdutoInvalidoException;
import school.sptech.exceptions.ProdutoNaoEncontradoException;

@DisplayName("Exceptions")
public class ExceptionsTest {

    @Nested
    @DisplayName("Exceptions 1. Herança")
    class HerancaTest {

        @Test
        @DisplayName("1. As exceptions devem ser unchecked")
        void test1() {
            assertAll(
                  () -> assertEquals(RuntimeException.class,
                        ProdutoInvalidoException.class.getSuperclass(),
                        "ProdutoInvalidoException deve herdar de RuntimeException"),
                  () -> assertEquals(RuntimeException.class,
                        ProdutoNaoEncontradoException.class.getSuperclass(),
                        "ProdutoNaoEncontradoException deve herdar de RuntimeException"),
                  () -> assertEquals(RuntimeException.class,
                        PersistenciaException.class.getSuperclass(),
                        "PersistenciaException deve herdar de RuntimeException")
            );
        }
    }
}
