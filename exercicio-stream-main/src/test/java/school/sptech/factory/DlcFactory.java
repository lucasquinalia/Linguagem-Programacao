package school.sptech.factory;

import java.util.ArrayList;
import java.util.List;
import school.sptech.Dlc;
import school.sptech.Genero;
import school.sptech.util.EnumConstantMapping;
import school.sptech.util.ObjectFieldBuilder;

public class DlcFactory {

  public static Object build(String nome, Double preco, List<String> generos, List<?> plataformas, String desenvolvedora, String conteudo) throws ReflectiveOperationException {
    List<Genero> generosEnum = new ArrayList<>();

    for (String genero : generos) {
      generosEnum.add(EnumConstantMapping.getEnumConstant(Genero.class, genero));
    }

    return new ObjectFieldBuilder<>(Dlc.class)
        .with("nome", nome)
        .with("preco", preco)
        .with("generos", generosEnum)
        .with("plataformas", new ArrayList<>(plataformas))
        .with("desenvolvedora", desenvolvedora)
        .with("conteudo", conteudo)
        .build();
  }
}
