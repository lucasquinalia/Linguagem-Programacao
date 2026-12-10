package school.sptech.provider.loja;

import static school.sptech.provider.ProdutosFixture.golDePlaca;
import static school.sptech.provider.ProdutosFixture.ilhasDoNorte;
import static school.sptech.provider.ProdutosFixture.reinoPerdido;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.ProdutoFactory;
import school.sptech.provider.ProdutosFixture;

public class GetFaturamentoFranquiaProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        // segunda DLC do Reino Perdido: 19.90 x 500 = 9950.00
        Object segundaDlc = ProdutoFactory.dlc("Reino Perdido: Trilha Sonora", "Pixel Forge", "RPG",
              19.90, 500, "Reino Perdido");

        return Stream.of(
              Arguments.of("jogo com uma DLC", ProdutosFixture.todos(), "Reino Perdido", 279800.0),
              Arguments.of("jogo com duas DLCs (DLC aparece antes do jogo na lista)",
                    List.of(segundaDlc, reinoPerdido(), ilhasDoNorte()), "Reino Perdido", 289750.0),
              Arguments.of("jogo sem DLC", ProdutosFixture.todos(), "Gol de Placa", 374750.0),
              Arguments.of("ignorando maiúsculas/minúsculas", ProdutosFixture.todos(), "turbo MANIA",
                    314550.0),
              Arguments.of("DLC de outro jogo não entra na soma",
                    List.of(golDePlaca(), ilhasDoNorte()), "Gol de Placa", 374750.0)
        );
    }
}
