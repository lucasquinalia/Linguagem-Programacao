package school.sptech;

public class Livro extends Produto {

    private String editora;
    private String autor;
    private Integer qtdPaginas;
    private Formato formato;

    public Livro(String nome, Raridade raridade, String editora, String autor, Integer qtdPaginas, Formato formato) {
        super(nome, raridade);
        this.editora = editora;
        this.autor = autor;
        this.qtdPaginas = qtdPaginas;
        this.formato = formato;
    }

    @Override
    public Double calcularPreco() {
        Double valorFinal = 0.0;

        if (formato.equals(Formato.DIGITAL)) {
            valorFinal = qtdPaginas * 0.2;
        } else if (formato.equals(Formato.COMUM)) {
            valorFinal = qtdPaginas * 0.3;
        } else if (formato.equals(Formato.CAPA_DURA)) {
            valorFinal = qtdPaginas * 0.4;
        }

        valorFinal += valorFinal * (this.getRaridade().getAdicionalPorcentagem() / 100);

        return valorFinal;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getQtdPaginas() {
        return qtdPaginas;
    }

    public void setQtdPaginas(Integer qtdPaginas) {
        this.qtdPaginas = qtdPaginas;
    }

    public Formato getFormato() {
        return formato;
    }

    public void setFormato(Formato formato) {
        this.formato = formato;
    }
}
