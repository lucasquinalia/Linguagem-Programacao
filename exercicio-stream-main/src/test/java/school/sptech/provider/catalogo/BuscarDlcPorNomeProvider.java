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
public class BuscarDlcPorNomeProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g2, f.dlcErdtree));
        Object c3 = CatalogoFactory.build(List.of(f.g2, f.g6, f.dlcErdtree, f.dlcAshes));
        Object c4 = CatalogoFactory.build(List.of(f.g1, f.dlcErdtree));

        return Stream.of(
              Arguments.of(c1, "Shadow of the Erdtree", null, "Catálogo vazio"),
              Arguments.of(c2, "Shadow of the Erdtree", f.dlcErdtree, "Nome exatamente igual"),
              Arguments.of(c2, "shadow of the erdtree", f.dlcErdtree, "Nome em minúsculas"),
              Arguments.of(c3, "ASHES OF ARIANDEL", f.dlcAshes, "Nome em maiúsculas, com várias DLCs no catálogo"),
              Arguments.of(c2, "Elden Ring", null, "Jogo comum não deve ser considerado"),
              Arguments.of(c4, "Blood and Wine", null, "DLC que não está no catálogo")
        );
    }
}
