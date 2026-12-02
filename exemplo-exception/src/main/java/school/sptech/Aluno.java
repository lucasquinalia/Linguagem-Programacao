package school.sptech;

import school.sptech.exceptions.AlunoInvalidoException;
import school.sptech.exceptions.DocumentoInvalidoException;
import school.sptech.exceptions.NotaInvalidaException;

public class Aluno {

    private String nome;
    private String documento;
    private Double nota;
    private Double individual;

    public Aluno(String nome, String documento) throws AlunoInvalidoException {
        if (nome == null || documento == null) {
            throw new AlunoInvalidoException("Nome e documento obrigatórios");
        }

        this.nome = nome;
        this.documento = documento;
    }

    public Double calcularNotaFinal() {
        if (nota == null ||  individual == null) {
            throw new NotaInvalidaException("Ambas as notas são obrigatórias no cálculo final");
        }

        return nota * 0.3 + individual * 0.7;
    }

    public void atualizarDocumento(String novoDocumento) {
        if (novoDocumento == null || novoDocumento.isBlank() || novoDocumento.length() != 11 || novoDocumento.equals(documento)) {
            throw new DocumentoInvalidoException("O novo documento não deve ser nulo e nem vazio, além de ter que possuir 11 caracteres e ser diferente do documento original");
        }

        this.documento = novoDocumento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Double getIndividual() {
        return individual;
    }

    public void setIndividual(Double individual) {
        this.individual = individual;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", documento='" + documento + '\'' +
                ", nota=" + nota +
                ", individual=" + individual +
                '}';
    }
}
