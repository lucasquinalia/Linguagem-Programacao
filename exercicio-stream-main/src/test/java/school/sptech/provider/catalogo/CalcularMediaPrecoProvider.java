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
public class CalcularMediaPrecoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1));
        Object c3 = CatalogoFactory.build(List.of(f.g1, f.g2));
        Object c4 = CatalogoFactory.build(List.of(f.g3, f.g5));
        Object c5 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g4));
        Object c6 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g3, f.g4, f.g5, f.g6, f.g7, f.g8, f.g9));

        return Stream.of(
              Arguments.of(c1, 0.0, "Catálogo vazio"),
              Arguments.of(c2, 199.90, "Catálogo com um jogo"),
              Arguments.of(c3, 224.90, "Catálogo com dois jogos"),
              Arguments.of(c4, 60.49, "Catálogo com dois jogos baratos"),
              Arguments.of(c5, 249.60, "Catálogo com três jogos"),
              Arguments.of(c6, 188.62, "Catálogo com nove jogos")
        );
    }
}
