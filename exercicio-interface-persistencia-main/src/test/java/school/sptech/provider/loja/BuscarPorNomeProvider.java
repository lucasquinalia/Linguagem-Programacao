package school.sptech.provider.loja;

import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.provider.ProdutosFixture;

public class BuscarPorNomeProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("nome exato de um jogo", ProdutosFixture.todos(), "Turbo Mania", 2),
              Arguments.of("nome exato de uma DLC", ProdutosFixture.todos(),
                    "Reino Perdido: Ilhas do Norte", 1),
              Arguments.of("ignorando maiúsculas/minúsculas", ProdutosFixture.todos(),
                    "gol de PLACA", 3),
              Arguments.of("último produto da lista", ProdutosFixture.todos(), "Império de Areia", 5)
        );
    }
}
