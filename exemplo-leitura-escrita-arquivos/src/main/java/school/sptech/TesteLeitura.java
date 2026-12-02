package school.sptech;

import java.util.List;

public class TesteLeitura {

    public static void main(String[] args) {
        Leitor leitor = new Leitor();
        leitor.ler("teste.txt");
        System.out.println("Arquivo lido");

        List<Livro> livros = leitor.importarLivros("base-dados-livro.csv");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
        System.out.println("Livros importados com sucesso");
    }
}
