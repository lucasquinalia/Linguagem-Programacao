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
public class BuscarJogoQueTemDlcProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        CatalogoFixture f = new CatalogoFixture();

        Object dlcErdtree2 = DlcFactory.build("Shadow Pack 2", 99.90, List.of("RPG", "SOULSLIKE", "ACAO"), List.of(f.ps5), "FromSoftware", "Itens extras");
        Object dlcDesenvolvedoraMaiuscula = DlcFactory.build("Shadow Pack 3", 99.90, List.of("RPG", "SOULSLIKE", "ACAO"), List.of(f.ps5), "FROMSOFTWARE", "Itens extras");

        Object c1 = CatalogoFactory.build(List.of());
        Object c2 = CatalogoFactory.build(List.of(f.g1, f.g2));
        Object c3 = CatalogoFactory.build(List.of(f.g2, f.dlcErdtree));
        Object c4 = CatalogoFactory.build(List.of(f.g2, f.g6, f.dlcErdtree));
        Object c5 = CatalogoFactory.build(List.of(f.dlcErdtree, f.g2, f.g8, f.g9, f.gDmc, f.dlcSeparateWays, f.g6));
        Object c6 = CatalogoFactory.build(List.of(f.dlcErdtree));
        Object c7 = CatalogoFactory.build(List.of(f.g2, f.dlcErdtree, dlcErdtree2));
        Object c8 = CatalogoFactory.build(List.of(f.g2, dlcDesenvolvedoraMaiuscula));
        Object c9 = CatalogoFactory.build(List.of(f.g6, f.g2, f.dlcAshes, f.dlcErdtree));

        return Stream.of(
              Arguments.of(c1, List.of(), "Catálogo vazio"),
              Arguments.of(c2, List.of(), "Catálogo sem DLCs"),
              Arguments.of(c3, List.of(f.g2), "Um jogo com uma DLC"),
              Arguments.of(c4, List.of(f.g2), "Jogo da mesma desenvolvedora, mas com gêneros diferentes, não tem a DLC"),
              Arguments.of(c5, List.of(f.g2, f.g8), "Dois jogos com DLC entre jogos da mesma desenvolvedora sem DLC"),
              Arguments.of(c6, List.of(), "DLC sem o jogo no catálogo"),
              Arguments.of(c7, List.of(f.g2), "Jogo com duas DLCs deve aparecer apenas uma vez"),
              Arguments.of(c8, List.of(f.g2), "Desenvolvedora da DLC escrita com maiúsculas e minúsculas diferentes"),
              Arguments.of(c9, List.of(f.g6, f.g2), "Jogos retornados na ordem do catálogo")
        );
    }
}
