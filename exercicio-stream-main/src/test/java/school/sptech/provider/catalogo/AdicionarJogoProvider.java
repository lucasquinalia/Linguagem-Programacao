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
public class AdicionarJogoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2));
        Object c3 = CatalogoFactory.build(List.of(f.g4, f.g1, f.g5));
        Object c4 = CatalogoFactory.build(List.of(f.g7));

        return Stream.of(
              Arguments.of(c1, f.g1, List.of(f.g1), "Catálogo vazio"),
              Arguments.of(c2, f.g3, List.of(f.g1, f.g2, f.g3), "Catálogo com dois jogos"),
              Arguments.of(c3, f.g2, List.of(f.g4, f.g1, f.g5, f.g2), "O jogo deve ser adicionado ao final da lista"),
              Arguments.of(c4, f.g9, List.of(f.g7, f.g9), "Catálogo com um jogo")
        );
    }
}
