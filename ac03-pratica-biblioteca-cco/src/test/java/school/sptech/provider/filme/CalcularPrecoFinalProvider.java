package school.sptech.provider.filme;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.ItemFactory;
import school.sptech.provider.Cenarios;

public class CalcularPrecoFinalProvider {

    // filme, esperado
    public static class AteCentoEVinte extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("81 minutos e preço base 20.00: deve retornar 20.00", ItemFactory.filme("Toy Story", 20.0, 81), 20.0),
                  cenario("120 minutos e preço base 60.00: deve retornar 60.00", ItemFactory.filme("Matrix", 60.0, 120), 60.0)
            );
        }
    }

    public static class MaisDeCentoEVinte extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("121 minutos e preço base 50.00: deve retornar 55.00", ItemFactory.filme("Duna", 50.0, 121), 55.0),
                  cenario("150 minutos e preço base 40.00: deve retornar 44.00", ItemFactory.filme("Oppenheimer", 40.0, 150), 44.0),
                  cenario("169 minutos e preço base 30.00: deve retornar 33.00", ItemFactory.filme("Interestelar", 30.0, 169), 33.0)
            );
        }
    }
}
