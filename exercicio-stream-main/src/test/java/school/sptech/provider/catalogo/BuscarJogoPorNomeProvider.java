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
public class BuscarJogoPorNomeProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object hadesRepetido = JogoFactory.build("Hades", 10.0, List.of("ACAO"), List.of(f.steam), "Outra Desenvolvedora");

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g3));
        Object c3 = CatalogoFactory.build(List.of(f.g5, hadesRepetido));

        return Stream.of(
              Arguments.of(c1, "Hades", null, "Catálogo vazio"),
              Arguments.of(c2, "Elden Ring", f.g2, "Nome exatamente igual"),
              Arguments.of(c2, "elden ring", f.g2, "Nome em minúsculas"),
              Arguments.of(c2, "HOLLOW KNIGHT", f.g3, "Nome em maiúsculas"),
              Arguments.of(c2, "Hades", null, "Jogo que não está no catálogo"),
              Arguments.of(c2, "God", null, "Nome parcial não deve ser encontrado"),
              Arguments.of(c3, "Hades", f.g5, "Deve retornar o primeiro jogo com o nome")
        );
    }
}
