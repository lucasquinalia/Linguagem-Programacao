package school.sptech.provider.jogo;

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
        Categoria fps = EnumConstantMapping.getEnumConstant(Categoria.class, "FPS");
        Class<ProdutoInvalidoException> invalido = ProdutoInvalidoException.class;

        return Stream.of(
              // válidos
              Arguments.of("Reino Perdido", "Pixel Forge", rpg, 199.90, 1200, null, "Jogo válido"),
              Arguments.of("Mira Certa", "Alvo Games", fps, 0.0, 0, null,
                    "Jogo gratuito e sem vendas (limites)"),

              // nome inválido
              Arguments.of(null, "Pixel Forge", rpg, 199.90, 1200, invalido, "Nome nulo"),
              Arguments.of("", "Pixel Forge", rpg, 199.90, 1200, invalido, "Nome vazio"),
              Arguments.of("   ", "Pixel Forge", rpg, 199.90, 1200, invalido, "Nome em branco"),

              // desenvolvedora inválida
              Arguments.of("Reino Perdido", null, rpg, 199.90, 1200, invalido, "Desenvolvedora nula"),
              Arguments.of("Reino Perdido", "", rpg, 199.90, 1200, invalido, "Desenvolvedora vazia"),

              // categoria inválida
              Arguments.of("Reino Perdido", "Pixel Forge", null, 199.90, 1200, invalido,
                    "Categoria nula"),

              // preço inválido
              Arguments.of("Reino Perdido", "Pixel Forge", rpg, null, 1200, invalido, "Preço nulo"),
              Arguments.of("Reino Perdido", "Pixel Forge", rpg, -0.01, 1200, invalido,
                    "Preço negativo"),

              // quantidade vendida inválida
              Arguments.of("Reino Perdido", "Pixel Forge", rpg, 199.90, null, invalido,
                    "Quantidade vendida nula"),
              Arguments.of("Reino Perdido", "Pixel Forge", rpg, 199.90, -1, invalido,
                    "Quantidade vendida negativa")
        );
    }
}
