package school.sptech.provider.loja;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.provider.ProdutosFixture;

public class GetProdutosPorCategoriaProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("RPG: jogo e DLC", ProdutosFixture.todos(), "RPG", List.of(
                    "Jogo|Reino Perdido|Pixel Forge|RPG|199.9|1200",
                    "Dlc|Reino Perdido: Ilhas do Norte|Pixel Forge|RPG|49.9|800|Reino Perdido")),
              Arguments.of("CORRIDA: mantém a ordem da persistência", ProdutosFixture.todos(),
                    "CORRIDA", List.of(
                          "Jogo|Turbo Mania|Velozes Studio|CORRIDA|89.9|3000",
                          "Dlc|Turbo Mania: Pistas Noturnas|Velozes Studio|CORRIDA|29.9|1500|Turbo Mania")),
              Arguments.of("ESPORTE: um produto", ProdutosFixture.todos(), "ESPORTE", List.of(
                    "Jogo|Gol de Placa|Bola Games|ESPORTE|149.9|2500")),
              Arguments.of("FPS: nenhum produto deve retornar lista vazia", ProdutosFixture.todos(),
                    "FPS", List.of()),
              Arguments.of("loja vazia deve retornar lista vazia", List.of(), "RPG", List.of())
        );
    }
}
