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
public class AdicionarPlataformaProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        // Cada cenário usa a sua própria massa de dados, pois as plataformas dos jogos são alteradas
        CatalogoFixture a = new CatalogoFixture();
        CatalogoFixture b = new CatalogoFixture();
        CatalogoFixture c = new CatalogoFixture();
        CatalogoFixture d = new CatalogoFixture();
        CatalogoFixture e = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of(a.g1, a.g4));
        Object c2 = CatalogoFactory.build(List.of(b.g1, b.g4));
        Object c3 = CatalogoFactory.build(List.of(c.g1, c.g4));
        Object c4 = CatalogoFactory.build(List.of(d.g1, d.g4));
        Object c5 = CatalogoFactory.build(List.of(e.g1, e.g2, e.g7, e.g5));

        // (catalogo, plataforma, nomeJogos, plataformas esperadas de cada jogo do catálogo, cenario)
        return Stream.of(
              Arguments.of(c1, a.steam, List.of("God of War"),
                    List.of(List.of(a.ps4, a.ps5, a.steam), List.of(a.nswitch)),
                    "Plataforma adicionada a um jogo, ao final da lista"),
              Arguments.of(c2, b.steam, List.of("god of war", "ZELDA: BREATH OF THE WILD"),
                    List.of(List.of(b.ps4, b.ps5, b.steam), List.of(b.nswitch, b.steam)),
                    "Nomes dos jogos ignorando maiúsculas e minúsculas"),
              Arguments.of(c3, c.steam, List.of(),
                    List.of(List.of(c.ps4, c.ps5), List.of(c.nswitch)),
                    "Lista de nomes vazia"),
              Arguments.of(c4, d.steam, List.of("Jogo Inexistente"),
                    List.of(List.of(d.ps4, d.ps5), List.of(d.nswitch)),
                    "Nome que não corresponde a nenhum jogo"),
              Arguments.of(c5, e.ps4, List.of("Halo Infinite", "Hades", "Elden Ring"),
                    List.of(List.of(e.ps4, e.ps5), List.of(e.ps5, e.xbox, e.steam, e.ps4),
                          List.of(e.xbox, e.ps4), List.of(e.steam, e.nswitch, e.ps4)),
                    "Vários jogos, apenas os informados recebem a plataforma")
        );
    }
}
