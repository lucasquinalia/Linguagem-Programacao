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
public class AdicionarDlcNoJogoProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object c1 = CatalogoFactory.build(List.of(f.g2));
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2, f.g6));
        Object c3 = CatalogoFactory.build(List.of(f.g3));
        Object c4 = CatalogoFactory.build(List.of(f.g8, f.g9));

        // (catalogo, jogo esperado, nomeJogo, nomeDlc, precoDlc, conteudo, cenario)
        return Stream.of(
              Arguments.of(c1, f.g2, "Elden Ring", "Shadow of the Erdtree", 149.90, "Nova região e novos chefes", "Catálogo com um jogo"),
              Arguments.of(c2, f.g6, "dark souls iii", "Ashes of Ariandel", 89.90, "Novas áreas", "Nome do jogo em minúsculas"),
              Arguments.of(c3, f.g3, "Hollow Knight", "The Grimm Troupe", 19.90, "Novo evento e novos chefes", "Jogo com várias plataformas e gêneros"),
              Arguments.of(c4, f.g9, "STREET FIGHTER 6", "Season Pass", 129.90, "Novos lutadores", "Nome do jogo em maiúsculas")
        );
    }
}
