package school.sptech.util;

import java.util.ArrayList;
import java.util.List;
import school.sptech.Dlc;
import school.sptech.Produto;

/**
 * Descreve produtos como texto ("Tipo|nome|desenvolvedora|CATEGORIA|preco|qtdVendida[|jogoBase]")
 * para que as asserções mostrem mensagens legíveis.
 */
public class ProdutoUtil {

    public static Object campo(Object produto, String nomeCampo) throws ReflectiveOperationException {
        Class<?> clazz = nomeCampo.equals("jogoBase") ? Dlc.class : Produto.class;
        return new ObjectFieldMapping<>(clazz).get(nomeCampo).get(produto);
    }

    public static String descrever(Object produto) throws ReflectiveOperationException {
        if (produto == null) {
            return null;
        }

        String descricao = String.format("%s|%s|%s|%s|%s|%s",
              produto.getClass().getSimpleName(),
              campo(produto, "nome"),
              campo(produto, "desenvolvedora"),
              campo(produto, "categoria"),
              campo(produto, "preco"),
              campo(produto, "qtdVendida"));

        if (Dlc.class.isInstance(produto)) {
            descricao += "|" + campo(produto, "jogoBase");
        }

        return descricao;
    }

    public static List<String> descrever(List<?> produtos) throws ReflectiveOperationException {
        List<String> descricoes = new ArrayList<>();
        for (Object produto : produtos) {
            descricoes.add(descrever(produto));
        }
        return descricoes;
    }
}
