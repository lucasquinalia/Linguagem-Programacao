package school.sptech.factory;

import school.sptech.Dlc;
import school.sptech.Jogo;
import school.sptech.util.ObjectFieldBuilder;

public class ProdutoFactory {

    public static Object jogo(String nome, String desenvolvedora, String categoria, Double preco,
          Integer qtdVendida) throws ReflectiveOperationException {
        return new ObjectFieldBuilder<>(Jogo.class)
              .with("nome", nome)
              .with("desenvolvedora", desenvolvedora)
              .withEnum("categoria", categoria)
              .with("preco", preco)
              .with("qtdVendida", qtdVendida)
              .build();
    }

    public static Object dlc(String nome, String desenvolvedora, String categoria, Double preco,
          Integer qtdVendida, String jogoBase) throws ReflectiveOperationException {
        return new ObjectFieldBuilder<>(Dlc.class)
              .with("nome", nome)
              .with("desenvolvedora", desenvolvedora)
              .withEnum("categoria", categoria)
              .with("preco", preco)
              .with("qtdVendida", qtdVendida)
              .with("jogoBase", jogoBase)
              .build();
    }
}
