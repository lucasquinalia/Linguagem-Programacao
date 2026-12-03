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
public class BuscarJogoExclusivoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g2, f.g3));
        Object c3 = CatalogoFactory.build(List.of(f.g1, f.g4, f.g7));
        Object c4 = CatalogoFactory.build(List.of(f.g9, f.g7, f.g2, f.g1, f.g5, f.g4, f.g8));
        Object c5 = CatalogoFactory.build(List.of(f.g5));

        return Stream.of(
              Arguments.of(c1, List.of(), "Catálogo vazio"),
              Arguments.of(c2, List.of(), "Nenhum jogo exclusivo"),
              Arguments.of(c3, List.of(f.g1, f.g4, f.g7), "Todos os jogos são exclusivos"),
              Arguments.of(c4, List.of(f.g7, f.g1, f.g4), "Jogos exclusivos intercalados com multiplataforma"),
              Arguments.of(c5, List.of(), "Jogo em plataformas de empresas diferentes")
        );
    }
}
