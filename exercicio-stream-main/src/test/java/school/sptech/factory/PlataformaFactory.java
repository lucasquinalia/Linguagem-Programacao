package school.sptech.factory;

import school.sptech.Plataforma;
import school.sptech.util.ObjectFieldBuilder;

public class PlataformaFactory {

  public static Object build(String nome, String empresa) throws ReflectiveOperationException {
    return new ObjectFieldBuilder<>(Plataforma.class)
        .with("nome", nome)
        .with("empresa", empresa)
        .build();
  }
}
