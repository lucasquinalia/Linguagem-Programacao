package school.sptech.provider.dlc;

import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import school.sptech.Categoria;
import school.sptech.exceptions.ProdutoInvalidoException;
import school.sptech.util.EnumConstantMapping;

public class ConstructorProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) {
        Categoria rpg = EnumConstantMapping.getEnumConstant(Categoria.class, "RPG");
        Class<ProdutoInvalidoException> invalido = ProdutoInvalidoException.class;

        return Stream.of(
              // válidos
              Arguments.of("Ilhas do Norte", "Pixel Forge", rpg, 49.90, 800, "Reino Perdido", null,
                    "DLC válida"),

              // jogo base inválido
              Arguments.of("Ilhas do Norte", "Pixel Forge", rpg, 49.90, 800, null, invalido,
                    "Jogo base nulo"),
              Arguments.of("Ilhas do Norte", "Pixel Forge", rpg, 49.90, 800, "", invalido,
                    "Jogo base vazio"),
              Arguments.of("Ilhas do Norte", "Pixel Forge", rpg, 49.90, 800, "  ", invalido,
                    "Jogo base em branco"),

              // validações herdadas de Produto continuam valendo
              Arguments.of("", "Pixel Forge", rpg, 49.90, 800, "Reino Perdido", invalido,
                    "Nome vazio (validação de Produto)"),
              Arguments.of("Ilhas do Norte", "Pixel Forge", null, 49.90, 800, "Reino Perdido",
                    invalido, "Categoria nula (validação de Produto)"),
              Arguments.of("Ilhas do Norte", "Pixel Forge", rpg, -5.0, 800, "Reino Perdido",
                    invalido, "Preço negativo (validação de Produto)")
        );
    }
}
