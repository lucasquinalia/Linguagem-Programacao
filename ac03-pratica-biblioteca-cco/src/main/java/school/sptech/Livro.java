package school.sptech;

import school.sptech.exception.EmprestavelIndisponivelException;

public class Livro extends Item implements Emprestavel {

    private String autor;
    private Genero genero;
    private Boolean emprestado;
    private Integer totalEmprestimos;

    public Livro(String titulo, Integer ano, Double precoBase, String autor, Genero genero) {
        super(titulo, ano, precoBase);
        this.autor = autor;
        this.genero = genero;
        this.emprestado = false;
        this.totalEmprestimos = 0;
    }

    public Double calcularPrecoFinal() {
        Double preco = getPrecoBase() - (getPrecoBase() * genero.getPercentualDesconto());

        if (totalEmprestimos > 10) {
            preco *= 1.1;
        }

        return preco;
    }

    @Override
    public Boolean estaEmprestado() {
        return emprestado;
    }

    @Override
    public void emprestar() throws EmprestavelIndisponivelException {
        if (estaEmprestado()) {
            throw new EmprestavelIndisponivelException();
        }

        emprestado = true;
        totalEmprestimos += 1;
    }

    public String getAutor() {
        return autor;
    }

    public Genero getGenero() {
        return genero;
    }

    @Override
    public Integer getTotalEmprestimos() {
        return totalEmprestimos;
    }

    @Override
    public String getTitulo() {
        return super.getTitulo();
    }
}
