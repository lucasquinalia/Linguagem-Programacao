package school.sptech.provider.jogo;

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
              Arguments.of(ProdutoFactory.jogo("Reino Perdido", "Pixel Forge", "RPG", 199.90, 1200),
                    71964.0, "30% de 239880.00"),
              Arguments.of(ProdutoFactory.jogo("Turbo Mania", "Velozes Studio", "CORRIDA", 89.90,
                    3000), 80910.0, "30% de 269700.00"),
              Arguments.of(ProdutoFactory.jogo("Império de Areia", "Pixel Forge", "ESTRATEGIA", 0.0,
                    10000), 0.0, "Jogo gratuito")
        );
    }
}
