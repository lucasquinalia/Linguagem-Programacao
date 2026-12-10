package school.sptech.provider.loja;

import static school.sptech.provider.ProdutosFixture.ilhasDoNorte;
import static school.sptech.provider.ProdutosFixture.pistasNoturnas;
import static school.sptech.provider.ProdutosFixture.reinoPerdido;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.provider.ProdutosFixture;

public class GetTotalComissoesProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("todos os produtos", ProdutosFixture.todos(), 278014.5),
              Arguments.of("jogo (30%) e DLC (15%)", List.of(reinoPerdido(), ilhasDoNorte()),
                    77952.0),
              Arguments.of("somente DLCs", List.of(ilhasDoNorte(), pistasNoturnas()), 12715.5),
              Arguments.of("loja vazia deve retornar 0.0", List.of(), 0.0)
        );
    }
}
