package school.sptech.provider.banco;

import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.ProdutoFactory;

public class SalvarProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("Jogo (jogo_base deve ficar nulo)",
                    ProdutoFactory.jogo("Mira Certa", "Alvo Games", "FPS", 249.90, 4000),
                    "JOGO|Mira Certa|Alvo Games|FPS|249.90|4000|null"),
              Arguments.of("DLC (jogo_base preenchido)",
                    ProdutoFactory.dlc("Mira Certa: Mapas Extras", "Alvo Games", "FPS", 39.90, 1800,
                          "Mira Certa"),
                    "DLC|Mira Certa: Mapas Extras|Alvo Games|FPS|39.90|1800|Mira Certa"),
              Arguments.of("Jogo gratuito com acento no nome",
                    ProdutoFactory.jogo("Conquista do Império", "Pixel Forge", "ESTRATEGIA", 0.0, 0),
                    "JOGO|Conquista do Império|Pixel Forge|ESTRATEGIA|0.00|0|null")
        );
    }
}
