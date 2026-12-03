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
public class ExisteJogoDoGeneroProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g4));
        Object c3 = CatalogoFactory.build(List.of(f.g1, f.g4, f.g9));
        Object c4 = CatalogoFactory.build(List.of(f.g2, f.g3));
        Object c5 = CatalogoFactory.build(List.of(f.g5));
        Object c6 = CatalogoFactory.build(List.of(f.g7, f.g8));

        return Stream.of(
              Arguments.of(c1, "ACAO", false, "Catálogo vazio"),
              Arguments.of(c2, "LUTA", false, "Nenhum jogo do gênero LUTA"),
              Arguments.of(c3, "LUTA", true, "Último jogo é do gênero LUTA"),
              Arguments.of(c4, "ROGUELIKE", false, "Nenhum jogo do gênero ROGUELIKE"),
              Arguments.of(c5, "ROGUELIKE", true, "Único jogo é do gênero ROGUELIKE"),
              Arguments.of(c6, "TERROR", true, "Jogo com vários gêneros, um deles TERROR")
        );
    }
}
