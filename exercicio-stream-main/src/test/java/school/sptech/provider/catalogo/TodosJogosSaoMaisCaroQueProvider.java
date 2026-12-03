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
public class TodosJogosSaoMaisCaroQueProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2));
        Object c3 = CatalogoFactory.build(List.of(f.g1, f.g3));
        Object c4 = CatalogoFactory.build(List.of(f.g1));
        Object c5 = CatalogoFactory.build(List.of(f.g2, f.g4, f.g1));
        Object c6 = CatalogoFactory.build(List.of(f.g1, f.g7));

        return Stream.of(
              Arguments.of(c1, 100.0, true, "Catálogo vazio"),
              Arguments.of(c2, 100.0, true, "Todos os jogos custam mais que o preço de corte"),
              Arguments.of(c3, 100.0, false, "Um dos jogos custa menos que o preço de corte"),
              Arguments.of(c4, 199.90, false, "Preço igual ao preço de corte não é maior"),
              Arguments.of(c5, 199.0, true, "Menor preço é logo acima do preço de corte"),
              Arguments.of(c6, 199.0, false, "Um dos jogos custa exatamente o preço de corte")
        );
    }
}
