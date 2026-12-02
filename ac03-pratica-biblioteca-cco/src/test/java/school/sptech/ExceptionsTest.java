package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.EmprestavelIndisponivelException;
import school.sptech.exception.NaoEncontradoException;

@DisplayName("Exceptions")
public class ExceptionsTest {

    @Nested
    @DisplayName("Exceptions 1. Herança")
    class HerancaTest {

        @Test
        @DisplayName("1. DadoInvalidoException e NaoEncontradoException devem ser unchecked")
        void test1() {
            assertAll(
                  () -> assertEquals(RuntimeException.class, DadoInvalidoException.class.getSuperclass(),
                        "DadoInvalidoException deve herdar de RuntimeException"),
                  () -> assertEquals(RuntimeException.class, NaoEncontradoException.class.getSuperclass(),
                        "NaoEncontradoException deve herdar de RuntimeException")
            );
        }

        @Test
        @DisplayName("2. EmprestavelIndisponivelException deve ser checked")
        void test2() {
            assertEquals(Exception.class, EmprestavelIndisponivelException.class.getSuperclass(),
                  "EmprestavelIndisponivelException deve herdar de Exception");
        }
    }
}
