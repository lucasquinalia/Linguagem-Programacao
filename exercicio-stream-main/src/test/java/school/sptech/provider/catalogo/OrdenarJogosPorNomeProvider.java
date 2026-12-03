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
public class OrdenarJogosPorNomeProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object doom = JogoFactory.build("Doom", 100.0, List.of("FPS"), List.of(f.steam), "id Software");
        Object celeste = JogoFactory.build("celeste", 100.0, List.of("PLATAFORMA"), List.of(f.nswitch), "Maddy Makes Games");
        Object alanWake = JogoFactory.build("alan wake", 100.0, List.of("TERROR"), List.of(f.xbox), "Remedy");
        Object banjo = JogoFactory.build("Banjo-Kazooie", 100.0, List.of("PLATAFORMA"), List.of(f.xbox), "Rare");

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1));
        Object c3 = CatalogoFactory.build(List.of(f.g3, f.g1, f.g2));
        Object c4 = CatalogoFactory.build(List.of(f.g9, f.g7, f.g2, f.g1, f.g5, f.g4, f.g8, f.g6, f.g3));
        Object c5 = CatalogoFactory.build(List.of(doom, celeste, alanWake, banjo));

        return Stream.of(
              Arguments.of(c1, List.of(), "Catálogo vazio"),
              Arguments.of(c2, List.of(f.g1), "Catálogo com um jogo"),
              Arguments.of(c3, List.of(f.g2, f.g1, f.g3), "Catálogo com três jogos"),
              Arguments.of(c4, List.of(f.g6, f.g2, f.g1, f.g5, f.g7, f.g3, f.g8, f.g9, f.g4), "Catálogo com nove jogos fora de ordem"),
              Arguments.of(c5, List.of(alanWake, banjo, celeste, doom), "Ordenação deve ignorar maiúsculas e minúsculas")
        );
    }
}
