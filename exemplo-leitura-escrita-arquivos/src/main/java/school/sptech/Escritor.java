package school.sptech;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Escritor {

    // OutputStream -> fluxo de saída de bytes
    // FileOutputStream -> para escrever arquivos
    // ByteArrayOutputStream -> escrever em memória
    // PrintStream (extra) -> escreve a saída formatada
    public void escrever(String nomeArquivo, List<Produto> produtos) {
        // try-with-resources
        try (
                FileOutputStream outputStream = new FileOutputStream(nomeArquivo, false);
                OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
                BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "nome;preco;caegoria;estoqque";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Produto produto : produtos) {
                String linha = "%s;%.3f;%s;%d".formatted(produto.getNome(), produto.getPreco(), produto.getCategoria(), produto.getEstoque());
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
            // outputStream.close(); // se não fechar, é uma péssima prática
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo");
        }

    }
}
