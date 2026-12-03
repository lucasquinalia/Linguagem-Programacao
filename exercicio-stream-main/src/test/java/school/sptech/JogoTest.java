package school.sptech;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.lang.reflect.Method;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.provider.jogo.AdicionarPlataformaProvider;
import school.sptech.provider.jogo.EhExclusivoProvider;
import school.sptech.util.ObjectFieldMapping;

@DisplayName("Jogo")
public class JogoTest {

    @Nested
    @DisplayName("Jogo 1. Método - adicionarPlataforma")
    class AdicionarPlataformaTest {

        @ParameterizedTest(name = "{index}. {3}")
        @ArgumentsSource(AdicionarPlataformaProvider.class)
        @DisplayName("Deve adicionar a plataforma ao final da lista de plataformas")
        void test1(Object jogo, Object plataforma, List<?> expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Jogo.class.getDeclaredMethod("adicionarPlataforma", Plataforma.class);

            metodo.invoke(jogo, plataforma);

            ObjectFieldMapping<Jogo> mapping = new ObjectFieldMapping<>(Jogo.class);

            assertIterableEquals(expected, (List<?>) mapping.get("plataformas").get(jogo),
                  "A lista de plataformas deve conter a plataforma adicionada ao final");
        }
    }

    @Nested
    @DisplayName("Jogo 2. Método - ehExclusivo")
    class EhExclusivoTest {

        @ParameterizedTest(name = "{index}. {2}")
        @ArgumentsSource(EhExclusivoProvider.class)
        @DisplayName("Deve retornar se todas as plataformas do jogo são da mesma empresa")
        void test1(Object jogo, Boolean expected, String cenario)
              throws ReflectiveOperationException {
            Method metodo = Jogo.class.getDeclaredMethod("ehExclusivo");

            Object resposta = metodo.invoke(jogo);

            assertEquals(expected, resposta,
                  "Deve retornar true apenas se todas as plataformas forem da mesma empresa");
        }
    }
}
