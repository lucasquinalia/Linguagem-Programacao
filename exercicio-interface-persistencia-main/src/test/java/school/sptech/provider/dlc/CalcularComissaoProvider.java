package school.sptech.provider.dlc;

import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.ProdutoFactory;

public class CalcularComissaoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of(ProdutoFactory.dlc("Ilhas do Norte", "Pixel Forge", "RPG", 49.90, 800,
                    "Reino Perdido"), 5988.0, "15% de 39920.00"),
              Arguments.of(ProdutoFactory.dlc("Pistas Noturnas", "Velozes Studio", "CORRIDA", 29.90,
                    1500, "Turbo Mania"), 6727.5, "15% de 44850.00"),
              Arguments.of(ProdutoFactory.dlc("Pacote Grátis", "Pixel Forge", "RPG", 0.0, 500,
                    "Reino Perdido"), 0.0, "DLC gratuita")
        );
    }
}
