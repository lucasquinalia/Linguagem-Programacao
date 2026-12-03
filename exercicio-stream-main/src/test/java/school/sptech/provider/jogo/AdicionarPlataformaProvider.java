package school.sptech.provider.jogo;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.JogoFactory;
import school.sptech.factory.PlataformaFactory;
public class AdicionarPlataformaProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        Object ps4 = PlataformaFactory.build("PlayStation 4", "Sony");
        Object ps5 = PlataformaFactory.build("PlayStation 5", "Sony");
        Object xbox = PlataformaFactory.build("Xbox Series X", "Microsoft");
        Object steam = PlataformaFactory.build("Steam", "Valve");

        Object j1 = JogoFactory.build("Jogo A", 100.0, List.of("ACAO"), List.of(), "Dev A");
        Object j2 = JogoFactory.build("Jogo B", 100.0, List.of("ACAO"), List.of(ps4), "Dev B");
        Object j3 = JogoFactory.build("Jogo C", 100.0, List.of("RPG"), List.of(ps4, ps5), "Dev C");
        Object j4 = JogoFactory.build("Jogo D", 100.0, List.of("FPS"), List.of(xbox, ps5, ps4), "Dev D");

        return Stream.of(
              Arguments.of(j1, ps4, List.of(ps4), "Jogo sem plataformas"),
              Arguments.of(j2, xbox, List.of(ps4, xbox), "Jogo com uma plataforma"),
              Arguments.of(j3, steam, List.of(ps4, ps5, steam), "Plataforma deve ser adicionada ao final da lista"),
              Arguments.of(j4, steam, List.of(xbox, ps5, ps4, steam), "Jogo com três plataformas")
        );
    }
}
