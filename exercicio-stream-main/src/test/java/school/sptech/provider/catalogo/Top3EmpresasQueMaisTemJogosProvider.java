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
public class Top3EmpresasQueMaisTemJogosProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1));
        Object c3 = CatalogoFactory.build(List.of(f.g2, f.g6, f.g8, f.g9, f.g1));
        Object c4 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g3, f.g4, f.g5, f.g6, f.g7, f.g8, f.g9));
        Object c5 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g6, f.g8, f.g9, f.gDmc, f.g4));
        Object c6 = CatalogoFactory.build(List.of(f.g8, f.g9, f.g2));
        Object c7 = CatalogoFactory.build(List.of(f.g6, f.g2, f.g8, f.g1, f.g3, f.g5, f.g7));

        return Stream.of(
              Arguments.of(c1, List.of(), "Catálogo vazio"),
              Arguments.of(c2, List.of("Santa Monica Studio"), "Catálogo com uma única desenvolvedora"),
              Arguments.of(c3, List.of("Capcom", "FromSoftware", "Santa Monica Studio"), "Empate entre Capcom e FromSoftware desempatado pelo nome"),
              Arguments.of(c4, List.of("Capcom", "FromSoftware", "343 Industries"), "Empate entre as demais desempatado pelo nome"),
              Arguments.of(c5, List.of("Capcom", "FromSoftware", "Nintendo"), "Desenvolvedora com três jogos na frente"),
              Arguments.of(c6, List.of("Capcom", "FromSoftware"), "Menos de três desenvolvedoras no catálogo"),
              Arguments.of(c7, List.of("FromSoftware", "343 Industries", "Capcom"), "Uma desenvolvedora com dois jogos e as demais empatadas")
        );
    }
}
