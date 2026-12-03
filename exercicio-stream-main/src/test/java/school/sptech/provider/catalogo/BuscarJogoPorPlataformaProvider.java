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
public class BuscarJogoPorPlataformaProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object atari = PlataformaFactory.build("Atari 2600", "Atari");
        Object switchEquivalente = PlataformaFactory.build("nintendo switch", "NINTENDO");
        Object ps5OutraEmpresa = PlataformaFactory.build("PlayStation 5", "Microsoft");

        Object vazio = CatalogoFactory.build(List.of());
        Object todos = CatalogoFactory.build(List.of(f.g1, f.g2, f.g3, f.g4, f.g5, f.g6, f.g7, f.g8, f.g9));

        return Stream.of(
              Arguments.of(vazio, f.ps4, List.of(), "Catálogo vazio"),
              Arguments.of(todos, f.ps4, List.of(f.g1, f.g3, f.g6), "Jogos disponíveis no PlayStation 4"),
              Arguments.of(todos, f.xbox, List.of(f.g2, f.g3, f.g6, f.g7, f.g8), "Jogos disponíveis no Xbox Series X"),
              Arguments.of(todos, f.nswitch, List.of(f.g3, f.g4, f.g5), "Jogos disponíveis no Nintendo Switch"),
              Arguments.of(todos, atari, List.of(), "Plataforma que nenhum jogo possui"),
              Arguments.of(todos, switchEquivalente, List.of(f.g3, f.g4, f.g5), "Plataforma com o mesmo nome e empresa, escrita de outra forma"),
              Arguments.of(todos, ps5OutraEmpresa, List.of(), "Mesmo nome de plataforma, mas de outra empresa")
        );
    }
}
