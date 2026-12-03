package school.sptech.provider.jogo;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.JogoFactory;
import school.sptech.factory.PlataformaFactory;
public class EhExclusivoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        Object ps4 = PlataformaFactory.build("PlayStation 4", "Sony");
        Object ps5 = PlataformaFactory.build("PlayStation 5", "Sony");
        Object ps5Maiusculo = PlataformaFactory.build("PlayStation 5", "SONY");
        Object xbox = PlataformaFactory.build("Xbox Series X", "Microsoft");
        Object xboxOne = PlataformaFactory.build("Xbox One", "Microsoft");
        Object steam = PlataformaFactory.build("Steam", "Valve");

        Object j1 = JogoFactory.build("Jogo A", 100.0, List.of("ACAO"), List.of(), "Dev A");
        Object j2 = JogoFactory.build("Jogo B", 100.0, List.of("ACAO"), List.of(ps4), "Dev B");
        Object j3 = JogoFactory.build("Jogo C", 100.0, List.of("ACAO"), List.of(ps4, ps5), "Dev C");
        Object j4 = JogoFactory.build("Jogo D", 100.0, List.of("ACAO"), List.of(ps5, xbox), "Dev D");
        Object j5 = JogoFactory.build("Jogo E", 100.0, List.of("ACAO"), List.of(ps4, ps5Maiusculo), "Dev E");
        Object j6 = JogoFactory.build("Jogo F", 100.0, List.of("ACAO"), List.of(ps4, xbox, steam), "Dev F");
        Object j7 = JogoFactory.build("Jogo G", 100.0, List.of("ACAO"), List.of(xbox, xboxOne), "Dev G");
        Object j8 = JogoFactory.build("Jogo H", 100.0, List.of("ACAO"), List.of(xbox, ps4, xboxOne), "Dev H");

        return Stream.of(
              Arguments.of(j1, false, "Jogo sem plataformas"),
              Arguments.of(j2, true, "Uma única plataforma"),
              Arguments.of(j3, true, "Duas plataformas da Sony"),
              Arguments.of(j4, false, "Plataformas de Sony e Microsoft"),
              Arguments.of(j5, true, "Mesma empresa escrita com maiúsculas e minúsculas diferentes"),
              Arguments.of(j6, false, "Três empresas diferentes"),
              Arguments.of(j7, true, "Duas plataformas da Microsoft"),
              Arguments.of(j8, false, "Plataformas da Microsoft intercaladas com a Sony")
        );
    }
}
