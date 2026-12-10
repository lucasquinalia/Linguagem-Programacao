package school.sptech.provider;

import java.util.List;
import school.sptech.factory.ProdutoFactory;

/**
 * Mesmos produtos do dataset produtos.json e do arquivo produtos.csv.
 */
public class ProdutosFixture {

    public static Object reinoPerdido() throws ReflectiveOperationException {
        return ProdutoFactory.jogo("Reino Perdido", "Pixel Forge", "RPG", 199.90, 1200);
    }

    public static Object ilhasDoNorte() throws ReflectiveOperationException {
        return ProdutoFactory.dlc("Reino Perdido: Ilhas do Norte", "Pixel Forge", "RPG", 49.90, 800,
              "Reino Perdido");
    }

    public static Object turboMania() throws ReflectiveOperationException {
        return ProdutoFactory.jogo("Turbo Mania", "Velozes Studio", "CORRIDA", 89.90, 3000);
    }

    public static Object golDePlaca() throws ReflectiveOperationException {
        return ProdutoFactory.jogo("Gol de Placa", "Bola Games", "ESPORTE", 149.90, 2500);
    }

    public static Object pistasNoturnas() throws ReflectiveOperationException {
        return ProdutoFactory.dlc("Turbo Mania: Pistas Noturnas", "Velozes Studio", "CORRIDA", 29.90,
              1500, "Turbo Mania");
    }

    public static Object imperioDeAreia() throws ReflectiveOperationException {
        return ProdutoFactory.jogo("Império de Areia", "Pixel Forge", "ESTRATEGIA", 0.0, 10000);
    }

    public static List<Object> todos() throws ReflectiveOperationException {
        return List.of(reinoPerdido(), ilhasDoNorte(), turboMania(), golDePlaca(), pistasNoturnas(),
              imperioDeAreia());
    }

    public static List<String> descricaoTodos() {
        return List.of(
              "Jogo|Reino Perdido|Pixel Forge|RPG|199.9|1200",
              "Dlc|Reino Perdido: Ilhas do Norte|Pixel Forge|RPG|49.9|800|Reino Perdido",
              "Jogo|Turbo Mania|Velozes Studio|CORRIDA|89.9|3000",
              "Jogo|Gol de Placa|Bola Games|ESPORTE|149.9|2500",
              "Dlc|Turbo Mania: Pistas Noturnas|Velozes Studio|CORRIDA|29.9|1500|Turbo Mania",
              "Jogo|Império de Areia|Pixel Forge|ESTRATEGIA|0.0|10000");
    }
}
