package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private Integer id;
    private List<Produto> produtos;

    public void adicionarProduto(Produto produto) {
        if (produto == null
                || produto.getPreco() == null
                || produto.getPreco() <= 0
                || produto.getNome() == null
                || produto.getNome().isBlank()
                || produto.getPeso() == null
                || produto.getPeso() <= 0) {
            return;
        }

        produtos.add(produto);
    }

    public void removerProduto(String nome) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().equalsIgnoreCase(nome)) {
                produtos.remove(i);
                i--;
            }
        }
    }

    public Produto buscarProdutoPorNome(String nome) {
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }

        return null;
    }

    public Double calcularValorTotal() {
        Double valorTotal = 0.0;

        for (Produto produto : produtos) {
            valorTotal += produto.calcularPrecoFinal();
        }

        return valorTotal;
    }

    public Double calcularTotalFrete() {
        Double valorTotal = 0.0;

        for (Produto produto : produtos) {
            valorTotal += produto.calcularFrete();
        }

        return valorTotal;
    }

    public List<Celular> buscarCelularesPorMarca(String marca) {
        List<Celular> celulares = new ArrayList<>();

        for (Produto produto : produtos) {
            if (produto instanceof Celular) {
                if (((Celular) produto).getMarca().equalsIgnoreCase(marca)) {
                    celulares.add((Celular) produto);
                }
            }
        }

        return celulares;
    }

    public List<Celular> buscarCelularesForaDaGarantia(Integer mesesDeUso) {
        List<Celular> celulares = new ArrayList<>();

        for (Produto produto : produtos) {
            if (produto instanceof Celular) {
                if (((Celular) produto).getGarantiaMeses() < mesesDeUso) {
                    celulares.add((Celular) produto);
                }
            }
        }

        return celulares;
    }

    public Produto buscarProdutoMaisBarato() {
        if (produtos == null || produtos.isEmpty()) {
            return null;
        }

        Integer indice = 0;

        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).calcularPrecoFinal() < produtos.get(indice).calcularPrecoFinal()) {
                indice = i;
            }
        }

        return produtos.get(indice);
    }

    public Produto buscarProdutoMaisCaro() {
        if (produtos == null || produtos.isEmpty()) {
            return null;
        }

        Integer indice = 0;

        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).calcularPrecoFinal() > produtos.get(indice).calcularPrecoFinal()) {
                indice = i;
            }
        }

        return produtos.get(indice);
    }

    public String buscarTipoProdutoMaisPresente() {
        if (produtos == null || produtos.isEmpty()) {
            return null;
        }

        Integer normal = 0;
        Integer roupa = 0;
        Integer celular = 0;

        for (Produto produto : produtos) {
            if (produto instanceof Celular) {
                celular++;
            } else if (produto instanceof Roupa) {
                roupa++;
            } else {
                normal++;
            }
        }

        List<Integer> quantidades = new ArrayList<>();
        quantidades.add(normal);
        quantidades.add(roupa);
        quantidades.add(celular);

        List<String> categorias = new ArrayList<>();
        categorias.add("normal");
        categorias.add("roupa");
        categorias.add("celular");

        Integer indiceMaior = 0;

        for (int i = 1; i < quantidades.size(); i++) {
            if (quantidades.get(indiceMaior) <  quantidades.get(i)) {
                indiceMaior = i;
            }
        }

        List<Integer> maiores = new ArrayList<>();

        for (int i = 0; i < quantidades.size(); i++) {
            if (quantidades.get(indiceMaior).equals(quantidades.get(i))) {
                maiores.add(i);
            }
        }

        if (maiores.size() != 1) {
            for (Produto produto : produtos) {
                String categoria = "";

                if (produto instanceof Celular) {
                    categoria = "celular";
                }  else if (produto instanceof Roupa) {
                    categoria = "roupa";
                } else {
                    categoria = "normal";
                }

                if (maiores.contains(categorias.indexOf(categoria))) {
                    return categoria;
                }
            }
        }

        return categorias.get(indiceMaior);
    }

    public List<Produto> buscarTopCincoProdutosMaisBaratos() {
        if (produtos == null || produtos.isEmpty()) {
            return null;
        }

        List<Produto> produtosOrdenados = new ArrayList<>(produtos);

        for (int i = 0; i < produtosOrdenados.size(); i++) {
            for (int j = 0; j < produtosOrdenados.size() - i - 1; j++) {
                if (produtosOrdenados.get(j).calcularPrecoFinal() > produtosOrdenados.get(j + 1).calcularPrecoFinal()) {
                    Produto produto = produtosOrdenados.get(j);

                    produtosOrdenados.set(j, produtosOrdenados.get(j + 1));
                    produtosOrdenados.set(j + 1, produto);
                }
            }
        }

        List<Produto> topCincoProdutos = new ArrayList<>();

        for (int i = 0; i < produtosOrdenados.size(); i++) {
            if (topCincoProdutos.size() != 5) {
                topCincoProdutos.add(produtosOrdenados.get(i));
            }
        }

        return topCincoProdutos;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
}
