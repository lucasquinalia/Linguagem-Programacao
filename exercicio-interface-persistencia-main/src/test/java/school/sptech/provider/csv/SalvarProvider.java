package school.sptech.provider.csv;

import static school.sptech.provider.ProdutosFixture.golDePlaca;
import static school.sptech.provider.ProdutosFixture.ilhasDoNorte;
import static school.sptech.provider.ProdutosFixture.reinoPerdido;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.factory.ProdutoFactory;

public class SalvarProvider implements ArgumentsProvider {

    static final String CABECALHO = "tipo;nome;desenvolvedora;categoria;preco;qtdVendida;jogoBase";

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext)
          throws Exception {
        return Stream.of(
              Arguments.of("arquivo inexistente: cria o cabeçalho e grava o jogo", null,
                    List.of(reinoPerdido()), List.of(
                          CABECALHO,
                          "JOGO;Reino Perdido;Pixel Forge;RPG;199.90;1200;")),
              Arguments.of("jogo e DLC: DLC grava o jogo base na última coluna", null,
                    List.of(reinoPerdido(), ilhasDoNorte()), List.of(
                          CABECALHO,
                          "JOGO;Reino Perdido;Pixel Forge;RPG;199.90;1200;",
                          "DLC;Reino Perdido: Ilhas do Norte;Pixel Forge;RPG;49.90;800;Reino Perdido")),
              Arguments.of("arquivo existente: não repete o cabeçalho e acrescenta ao final",
                    CABECALHO + "\nJOGO;Reino Perdido;Pixel Forge;RPG;199.90;1200;\n",
                    List.of(golDePlaca()), List.of(
                          CABECALHO,
                          "JOGO;Reino Perdido;Pixel Forge;RPG;199.90;1200;",
                          "JOGO;Gol de Placa;Bola Games;ESPORTE;149.90;2500;")),
              Arguments.of("preço com mais de 2 casas decimais deve ser arredondado", null,
                    List.of(ProdutoFactory.jogo("Mira Certa", "Alvo Games", "FPS", 59.999, 10)),
                    List.of(
                          CABECALHO,
                          "JOGO;Mira Certa;Alvo Games;FPS;60.00;10;"))
        );
    }
}
