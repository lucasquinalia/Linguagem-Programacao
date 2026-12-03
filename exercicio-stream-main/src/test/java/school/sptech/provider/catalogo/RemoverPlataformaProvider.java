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
public class RemoverPlataformaProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        // Cada cenário usa a sua própria massa de dados, pois as plataformas dos jogos são alteradas
        CatalogoFixture a = new CatalogoFixture();
        CatalogoFixture b = new CatalogoFixture();
        CatalogoFixture c = new CatalogoFixture();
        CatalogoFixture d = new CatalogoFixture();
        CatalogoFixture e = new CatalogoFixture();
        CatalogoFixture f = new CatalogoFixture();
        CatalogoFixture g = new CatalogoFixture();

        Object ps5EquivalenteE = PlataformaFactory.build("playstation 5", "SONY");

        Object c1 = CatalogoFactory.build(List.of(a.g1, a.g2));
        Object c2 = CatalogoFactory.build(List.of(b.g1, b.g2));
        Object c3 = CatalogoFactory.build(List.of(c.g1, c.g4));
        Object c4 = CatalogoFactory.build(List.of(d.g2, d.g3));
        Object c5 = CatalogoFactory.build(List.of(e.g1, e.g2));
        Object c6 = CatalogoFactory.build(List.of(f.g1, f.g2));
        Object c7 = CatalogoFactory.build(List.of(g.g3, g.g6));

        // (catalogo, plataforma, nomeJogos, plataformas esperadas de cada jogo do catálogo, cenario)
        return Stream.of(
              Arguments.of(c1, a.ps5, List.of("God of War", "Elden Ring"),
                    List.of(List.of(a.ps4), List.of(a.xbox, a.steam)),
                    "Plataforma removida de dois jogos"),
              Arguments.of(c2, b.ps5, List.of("Elden Ring"),
                    List.of(List.of(b.ps4, b.ps5), List.of(b.xbox, b.steam)),
                    "Apenas o jogo informado perde a plataforma"),
              Arguments.of(c3, c.nswitch, List.of("God of War"),
                    List.of(List.of(c.ps4, c.ps5), List.of(c.nswitch)),
                    "Jogo informado não possui a plataforma"),
              Arguments.of(c4, d.steam, List.of("elden ring"),
                    List.of(List.of(d.ps5, d.xbox), List.of(d.nswitch, d.steam, d.ps4, d.xbox)),
                    "Nome do jogo em minúsculas"),
              Arguments.of(c5, ps5EquivalenteE, List.of("God of War", "Elden Ring"),
                    List.of(List.of(e.ps4), List.of(e.xbox, e.steam)),
                    "Plataforma com o mesmo nome e empresa, escrita de outra forma"),
              Arguments.of(c6, f.ps4, List.of(),
                    List.of(List.of(f.ps4, f.ps5), List.of(f.ps5, f.xbox, f.steam)),
                    "Lista de nomes vazia"),
              Arguments.of(c7, g.xbox, List.of("Hollow Knight", "Dark Souls III"),
                    List.of(List.of(g.nswitch, g.steam, g.ps4), List.of(g.ps4, g.steam)),
                    "Plataforma no meio e no fim da lista de plataformas")
        );
    }
}
