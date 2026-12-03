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
public class AdicionarDlcNoJogoNaoEncontradoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2));
        Object c3 = CatalogoFactory.build(List.of(f.g2, f.dlcErdtree));
        Object c4 = CatalogoFactory.build(List.of(f.g1));

        return Stream.of(
              Arguments.of(c1, "Elden Ring", "Catálogo vazio"),
              Arguments.of(c2, "Hades", "Jogo que não está no catálogo"),
              Arguments.of(c3, "Shadow of the Erdtree", "Uma DLC não pode receber outra DLC"),
              Arguments.of(c4, "God", "Nome parcial não deve ser encontrado")
        );
    }
}
