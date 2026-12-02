package school.sptech;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import school.sptech.util.CampoUtil;
import school.sptech.util.EncapsulamentoUtil;
import school.sptech.util.EnumConstantMapping;

@DisplayName("Genero")
public class GeneroTest {

    static final Map<String, Double> DESCONTOS = Map.of(
          "FANTASIA", 0.0,
          "ROMANCE", 0.1,
          "TERROR", 0.0,
          "FICCAO", 0.05,
          "BIOGRAFIA", 0.2);

    @Nested
    @DisplayName("Genero 1. Constantes e atributo")
    class ConstantesTest {

        @Test
        @DisplayName("1. Deve ser um enum com as constantes FANTASIA, ROMANCE, TERROR, FICCAO e BIOGRAFIA")
        void test1() {
            assertTrue(Genero.class.isEnum(), "Genero deve ser um enum");

            Stream<Executable> validacoes = DESCONTOS.keySet().stream()
                  .map(nome -> () -> assertDoesNotThrow(() -> Genero.class.getDeclaredField(nome),
                        String.format("Genero deve possuir a constante %s", nome)));

            assertAll(validacoes);
        }

        @Test
        @DisplayName("2. Atributo percentualDesconto privado, do tipo Double e com getter")
        void test2() {
            assertAll(
                  () -> EncapsulamentoUtil.assertTipoAtributo(Genero.class, "percentualDesconto", Double.class),
                  () -> EncapsulamentoUtil.assertAtributosPrivados(Genero.class),
                  () -> EncapsulamentoUtil.assertApenasGetters(Genero.class)
            );
        }

        @Test
        @DisplayName("5. O atributo percentualDesconto deve ser final")
        void test5() {
            EncapsulamentoUtil.assertFinal(Genero.class, "percentualDesconto");
        }

        @Test
        @DisplayName("3. Cada gênero deve ter o seu percentual de desconto")
        void test3() {
            Stream<Executable> validacoes = DESCONTOS.entrySet().stream()
                  .map(entrada -> () -> {
                      Genero genero = EnumConstantMapping.getEnumConstant(Genero.class, entrada.getKey());
                      assertEquals(entrada.getValue(), CampoUtil.campo(genero, "percentualDesconto"),
                            String.format("O percentual de desconto de %s deve ser %.2f", entrada.getKey(),
                                  entrada.getValue()));
                  });

            assertAll(validacoes);
        }

        @Test
        @DisplayName("4. getPercentualDesconto deve retornar o percentual de cada gênero")
        void test4() {
            Stream<Executable> validacoes = DESCONTOS.entrySet().stream()
                  .map(entrada -> () -> {
                      Genero genero = EnumConstantMapping.getEnumConstant(Genero.class, entrada.getKey());
                      assertEquals(entrada.getValue(), Genero.class.getMethod("getPercentualDesconto").invoke(genero),
                            String.format("getPercentualDesconto de %s deve retornar %.2f", entrada.getKey(),
                                  entrada.getValue()));
                  });

            assertAll(validacoes);
        }
    }
}
