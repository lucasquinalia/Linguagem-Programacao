package school.sptech.provider.loja;

import static school.sptech.provider.ProdutosFixture.golDePlaca;
import static school.sptech.provider.ProdutosFixture.ilhasDoNorte;
import static school.sptech.provider.ProdutosFixture.reinoPerdido;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.provider.ProdutosFixture;

public class GetFaturamentoTotalProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("todos os produtos", ProdutosFixture.todos(), 969100.0),
              Arguments.of("jogo e DLC", List.of(reinoPerdido(), ilhasDoNorte()), 279800.0),
              Arguments.of("um produto", List.of(golDePlaca()), 374750.0),
              Arguments.of("loja vazia deve retornar 0.0", List.of(), 0.0)
        );
    }
}
