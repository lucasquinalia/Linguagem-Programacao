package school.sptech.factory;

import school.sptech.Filme;
import school.sptech.Livro;
import school.sptech.Revista;
import school.sptech.util.ObjectFieldBuilder;

/**
 * Monta os itens sem chamar o construtor do aluno (objenesis), para que um erro no construtor não
 * derrube os testes dos outros métodos.
 */
public class ItemFactory {

    public static Object livro(String titulo, Integer ano, Double precoBase, String autor,
          String genero, Boolean emprestado, Integer totalEmprestimos) throws ReflectiveOperationException {
        return new ObjectFieldBuilder<>(Livro.class)
              .with("titulo", titulo)
              .with("ano", ano)
              .with("precoBase", precoBase)
              .with("autor", autor)
              .withEnum("genero", genero)
              .with("emprestado", emprestado)
              .with("totalEmprestimos", totalEmprestimos)
              .build();
    }

    public static Object livro(String titulo, Double precoBase, String genero) throws ReflectiveOperationException {
        return livro(titulo, 2000, precoBase, "Autor", genero, false, 0);
    }

    public static Object filme(String titulo, Integer ano, Double precoBase, String diretor,
          Integer duracaoMinutos, Integer copias, Integer copiasEmprestadas, Integer totalEmprestimos)
          throws ReflectiveOperationException {
        return new ObjectFieldBuilder<>(Filme.class)
              .with("titulo", titulo)
              .with("ano", ano)
              .with("precoBase", precoBase)
              .with("diretor", diretor)
              .with("duracaoMinutos", duracaoMinutos)
              .with("copias", copias)
              .with("copiasEmprestadas", copiasEmprestadas)
              .with("totalEmprestimos", totalEmprestimos)
              .build();
    }

    public static Object filme(String titulo, Double precoBase, Integer duracaoMinutos)
          throws ReflectiveOperationException {
        return filme(titulo, 2000, precoBase, "Diretor", duracaoMinutos, 1, 0, 0);
    }

    public static Object revista(String titulo, Integer ano, Double precoBase, Integer edicao)
          throws ReflectiveOperationException {
        return new ObjectFieldBuilder<>(Revista.class)
              .with("titulo", titulo)
              .with("ano", ano)
              .with("precoBase", precoBase)
              .with("edicao", edicao)
              .build();
    }
}
