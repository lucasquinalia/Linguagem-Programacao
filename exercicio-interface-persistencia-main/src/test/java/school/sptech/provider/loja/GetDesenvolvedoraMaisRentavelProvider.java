package school.sptech.provider.loja;

import static school.sptech.provider.ProdutosFixture.golDePlaca;
import static school.sptech.provider.ProdutosFixture.imperioDeAreia;
import static school.sptech.provider.ProdutosFixture.pistasNoturnas;
import static school.sptech.provider.ProdutosFixture.turboMania;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.ProdutoFactory;
import school.sptech.provider.ProdutosFixture;

public class GetDesenvolvedoraMaisRentavelProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        // 99.90 x 1000 = 99900.00 -> Velozes Studio passa a somar 414450.00
        Object turboMania2 = ProdutoFactory.jogo("Turbo Mania 2", "Velozes Studio", "CORRIDA",
              99.90, 1000);

        return Stream.of(
              Arguments.of("todos os produtos (Bola Games: 374750.00)", ProdutosFixture.todos(),
                    "Bola Games"),
              Arguments.of("a soma dos produtos supera o produto mais vendido sozinho",
                    List.of(golDePlaca(), turboMania(), pistasNoturnas(), turboMania2),
                    "Velozes Studio"),
              Arguments.of("produto gratuito não soma faturamento",
                    List.of(imperioDeAreia(), ProdutoFactory.jogo("Mira Certa", "Alvo Games", "FPS",
                          1.0, 1)),
                    "Alvo Games"),
              Arguments.of("empate: retorna a desenvolvedora que aparece primeiro",
                    List.of(ProdutoFactory.jogo("Jogo A", "Alpha", "RPG", 10.0, 100),
                          ProdutoFactory.jogo("Jogo B", "Beta", "RPG", 20.0, 50)),
                    "Alpha"),
              Arguments.of("loja vazia deve retornar null", List.of(), null)
        );
    }
}
