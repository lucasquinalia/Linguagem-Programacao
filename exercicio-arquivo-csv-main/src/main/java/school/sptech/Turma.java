package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String nome;
    private List<Aluno> alunos = new ArrayList<>();

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null || aluno.getRa() == null || aluno.getRa().isBlank()) {
            return;
        }

        Boolean raRepetido = false;

        for (Aluno a : alunos) {
            if (a.getRa().equals(aluno.getRa())) {
                raRepetido = true;
            }
        }

        if (raRepetido) {
            return;
        }

        alunos.add(aluno);
    }

    public Double calcularMediaGeral() {
        if (alunos.isEmpty()) {
            return 0.0;
        }

        Double soma = 0.0;

        for (Aluno aluno : alunos) {
            soma += aluno.calcularMedia();
        }

        return soma / alunos.size();
    }

    public Aluno buscarAlunoMaiorMedia() {
        if (alunos.isEmpty()) {
            return null;
        }

        Integer indiceMaior = 0;

        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).calcularMedia() > alunos.get(indiceMaior).calcularMedia()) {
                indiceMaior = i;
            }
        }

        return alunos.get(indiceMaior);
    }

    public List<Aluno> filtrarPorSituacao(String situacao) {
        List<Aluno> alunosFiltrados = new ArrayList<>();

        for (Aluno aluno : alunos) {
            if (aluno.calcularSituacao().equals(situacao)) {
                alunosFiltrados.add(aluno);
            }
        }

        return alunosFiltrados;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
}
