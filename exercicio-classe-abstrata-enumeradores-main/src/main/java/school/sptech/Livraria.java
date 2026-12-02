package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Livraria {

    private String nome;
    private List<Produto> produtos;

    public Livraria(String nome) {
        this.nome = nome;
        this.produtos = new ArrayList<>();
    }

    public void adicionar(Produto produto) {
        if (produto == null) {
            return;
        }

        produtos.add(produto);
    }

    public void remover(String nomeProduto) {
        if (produtos.isEmpty() || nomeProduto == null) {
            return;
        }

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                produtos.remove(produto);
                break;
            }
        }
    }

    public Double calcularTotalLivros() {
        Double total = 0.0;

        if (produtos.isEmpty()) {
            return total;
        }

        for (Produto produto : produtos) {
            if (produto instanceof Livro) {
                total += produto.calcularPreco();
            }
        }

        return total;
    }

    public List<Livro> buscarLivrosPorFormato(Formato formato) {
        List<Livro> livros = new ArrayList<>();

        if (produtos.isEmpty() || formato == null) {
            return livros;
        }

        for (Produto produto : produtos) {
            if (produto instanceof Livro) {
                Livro livro = (Livro) produto;
                if (livro.getFormato().equals(formato)) {
                    livros.add(livro);
                }
            }
        }

        return livros;
    }

    public List<Produto> buscarPorRaridade(Raridade raridade) {
        List<Produto> produtosFiltrados = new ArrayList<>();

        if (produtos.isEmpty() || raridade == null) {
            return produtosFiltrados;
        }

        for (Produto produto : produtos) {
            if (produto.getRaridade().equals(raridade)) {
                produtosFiltrados.add(produto);
            }
        }

        return produtosFiltrados;
    }

    public Boolean existePorNome(String nomeProduto) {
        if (produtos.isEmpty() || nomeProduto == null) {
            return false;
        }

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                return true;
            }
        }

        return false;
    }

    public List<JogoTabuleiro> buscarPorQtdPecasMaior(Integer pecas) {
        List<JogoTabuleiro> jogos = new ArrayList<>();

        if (produtos.isEmpty() || pecas == null) {
            return jogos;
        }

        for (Produto produto : produtos) {
            if (produto instanceof JogoTabuleiro) {
                JogoTabuleiro jogo = (JogoTabuleiro) produto;
                if (jogo.getQtdPecas() > pecas) {
                    jogos.add(jogo);
                }
            }
        }

        return jogos;
    }

    public String getNome() {
        return nome;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }
}
