package school.sptech.provider.catalogo;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.CatalogoFactory;
import school.sptech.factory.DlcFactory;
import school.sptech.factory.JogoFactory;
import school.sptech.factory.PlataformaFactory;
public class BuscarJogoPorGeneroProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object todos = CatalogoFactory.build(List.of(f.g1, f.g2, f.g3, f.g4, f.g5, f.g6, f.g7, f.g8, f.g9));

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g4));
        Object c3 = CatalogoFactory.build(List.of(f.g7, f.g2));

        return Stream.of(
              Arguments.of(c1, "ACAO", List.of(), "Catálogo vazio"),
              Arguments.of(todos, "LUTA", List.of(f.g9), "Um único jogo do gênero LUTA"),
              Arguments.of(todos, "ACAO", List.of(f.g1, f.g2, f.g4, f.g5, f.g8), "Vários jogos do gênero ACAO"),
              Arguments.of(todos, "SOULSLIKE", List.of(f.g2, f.g3, f.g6), "Jogos que possuem SOULSLIKE entre vários gêneros"),
              Arguments.of(c2, "FPS", List.of(), "Nenhum jogo do gênero FPS"),
              Arguments.of(c3, "FPS", List.of(f.g7), "Jogo do gênero FPS na primeira posição")
        );
    }
}
