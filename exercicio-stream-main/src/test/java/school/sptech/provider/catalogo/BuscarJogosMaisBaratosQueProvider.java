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
public class BuscarJogosMaisBaratosQueProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g4));
        Object c3 = CatalogoFactory.build(List.of(f.g3, f.g1, f.g5));
        Object c4 = CatalogoFactory.build(List.of(f.g1, f.g3, f.g2, f.g5, f.g4));
        Object c5 = CatalogoFactory.build(List.of(f.g7));
        Object c6 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g3, f.g4, f.g5, f.g6, f.g7, f.g8, f.g9));

        return Stream.of(
              Arguments.of(c1, 100.0, List.of(), "Catálogo vazio"),
              Arguments.of(c2, 100.0, List.of(), "Nenhum jogo custa menos que o preço de corte"),
              Arguments.of(c3, 100.0, List.of(f.g3, f.g5), "Dois jogos mais baratos, mantendo a ordem do catálogo"),
              Arguments.of(c4, 200.0, List.of(f.g1, f.g3, f.g5), "Jogos intercalados com jogos mais caros"),
              Arguments.of(c5, 199.0, List.of(), "Preço igual ao preço de corte não é menor"),
              Arguments.of(c6, 250.0, List.of(f.g1, f.g2, f.g3, f.g5, f.g6, f.g7, f.g8, f.g9), "Todos exceto o jogo de 299.00")
        );
    }
}
