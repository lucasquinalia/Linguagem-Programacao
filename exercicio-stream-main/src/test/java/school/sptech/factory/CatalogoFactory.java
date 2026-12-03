package school.sptech.factory;

import java.util.ArrayList;
import java.util.List;
import school.sptech.Catalogo;
import school.sptech.util.ObjectFieldBuilder;

public class CatalogoFactory {

  public static Object build(List<?> jogos) throws ReflectiveOperationException {
    return new ObjectFieldBuilder<>(Catalogo.class)
        .with("jogos", new ArrayList<>(jogos))
        .build();
  }
}
