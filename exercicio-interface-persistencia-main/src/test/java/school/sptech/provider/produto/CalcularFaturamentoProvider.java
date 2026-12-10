package school.sptech.provider.produto;

import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.ProdutoFactory;

public class CalcularFaturamentoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of(ProdutoFactory.jogo("Reino Perdido", "Pixel Forge", "RPG", 199.90, 1200),
                    239880.0, "Jogo: 199.90 x 1200"),
              Arguments.of(ProdutoFactory.dlc("Ilhas do Norte", "Pixel Forge", "RPG", 49.90, 800,
                    "Reino Perdido"), 39920.0, "DLC: 49.90 x 800"),
              Arguments.of(ProdutoFactory.jogo("Império de Areia", "Pixel Forge", "ESTRATEGIA", 0.0,
                    10000), 0.0, "Jogo gratuito"),
              Arguments.of(ProdutoFactory.jogo("Lançamento", "Bola Games", "ESPORTE", 299.90, 0),
                    0.0, "Nenhuma venda")
        );
    }
}
