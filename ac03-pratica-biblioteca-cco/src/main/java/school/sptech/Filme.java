package school.sptech;

import school.sptech.exception.EmprestavelIndisponivelException;

public class Filme extends Item implements Emprestavel {

    private String diretor;
    private Integer duracaoMinutos;
    private Integer copias;
    private Integer copiasEmprestadas;
    private Integer totalEmprestimos;

    public Filme(String titulo, Integer ano, Double precoBase, String diretor, Integer duracaoMinutos, Integer copias) {
        super(titulo, ano, precoBase);
        this.diretor = diretor;
        this.duracaoMinutos = duracaoMinutos;
        this.copias = copias;
        this.copiasEmprestadas = 0;
        this.totalEmprestimos = 0;
    }

    @Override
    public Double calcularPrecoFinal() {
        if (duracaoMinutos > 120) {
            return getPrecoBase() * 1.1;
        }

        return getPrecoBase();
    }

    @Override
    public Boolean estaEmprestado() {
        if (copias.equals(copiasEmprestadas)) {
            return true;
        }

        return false;
    }

    @Override
    public void emprestar() throws EmprestavelIndisponivelException {
        if (estaEmprestado()) {
            throw new EmprestavelIndisponivelException();
        }

        copiasEmprestadas++;
        totalEmprestimos++;
    }

    public String getDiretor() {
        return diretor;
    }

    public Integer getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public Integer getCopias() {
        return copias;
    }

    public Integer getCopiasEmprestadas() {
        return copiasEmprestadas;
    }

    public Integer getTotalEmprestimos() {
        return totalEmprestimos;
    }
}
