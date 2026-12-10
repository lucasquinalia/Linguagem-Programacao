package school.sptech.provider.loja;

import static school.sptech.provider.ProdutosFixture.ilhasDoNorte;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.provider.ProdutosFixture;

public class GetFaturamentoFranquiaInvalidoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("jogo inexistente", ProdutosFixture.todos(), "Jogo que não existe"),
              Arguments.of("o nome informado é de uma DLC, não de um jogo", ProdutosFixture.todos(),
                    "Reino Perdido: Ilhas do Norte"),
              Arguments.of("só existe a DLC, o jogo base não está cadastrado",
                    List.of(ilhasDoNorte()), "Reino Perdido"),
              Arguments.of("loja vazia", List.of(), "Reino Perdido")
        );
    }
}
