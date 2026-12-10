package school.sptech.factory;

import school.sptech.Loja;
import school.sptech.util.ObjectFieldBuilder;

public class LojaFactory {

    public static Object build(String nome, Object persistencia) throws ReflectiveOperationException {
        return new ObjectFieldBuilder<>(Loja.class)
              .with("nome", nome)
              .with("persistencia", persistencia)
              .build();
    }
}
