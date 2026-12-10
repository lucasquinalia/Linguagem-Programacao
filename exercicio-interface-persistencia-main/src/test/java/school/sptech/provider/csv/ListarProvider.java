package school.sptech.provider.csv;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.provider.ProdutosFixture;

public class ListarProvider implements ArgumentsProvider {

    public static final String CABECALHO = "tipo;nome;desenvolvedora;categoria;preco;qtdVendida;jogoBase\n";

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) {
        return Stream.of(
              Arguments.of("6 produtos (jogos e DLCs, com acento)", CABECALHO
                          + "JOGO;Reino Perdido;Pixel Forge;RPG;199.90;1200;\n"
                          + "DLC;Reino Perdido: Ilhas do Norte;Pixel Forge;RPG;49.90;800;Reino Perdido\n"
                          + "JOGO;Turbo Mania;Velozes Studio;CORRIDA;89.90;3000;\n"
                          + "JOGO;Gol de Placa;Bola Games;ESPORTE;149.90;2500;\n"
                          + "DLC;Turbo Mania: Pistas Noturnas;Velozes Studio;CORRIDA;29.90;1500;Turbo Mania\n"
                          + "JOGO;Império de Areia;Pixel Forge;ESTRATEGIA;0.00;10000;\n",
                    ProdutosFixture.descricaoTodos()),
              Arguments.of("linhas em branco devem ser ignoradas", CABECALHO
                          + "JOGO;Turbo Mania;Velozes Studio;CORRIDA;89.90;3000;\n"
                          + "\n"
                          + "DLC;Turbo Mania: Pistas Noturnas;Velozes Studio;CORRIDA;29.90;1500;Turbo Mania\n"
                          + "\n",
                    List.of("Jogo|Turbo Mania|Velozes Studio|CORRIDA|89.9|3000",
                          "Dlc|Turbo Mania: Pistas Noturnas|Velozes Studio|CORRIDA|29.9|1500|Turbo Mania")),
              Arguments.of("arquivo só com cabeçalho deve retornar lista vazia", CABECALHO, List.of())
        );
    }
}
