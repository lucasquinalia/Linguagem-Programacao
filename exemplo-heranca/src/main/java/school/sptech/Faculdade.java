package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Faculdade {
    private String nome;
    private List<Aluno> alunos = new ArrayList<>();

    public Faculdade(String nome) {
        this.nome = nome;
    }

    public void martricular(Aluno aluno) {
        alunos.add(aluno);
    }

    public void exibirAlunos() {
        System.out.println("=".repeat(30));
        System.out.println("Alunos da faculdade:");

        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }

        System.out.println("=".repeat(30));
    }

    public Double calcularMediaFaculdade() {
        Double total = 0.0;

        for (Aluno aluno : alunos) {
            total += aluno.calcularNotaFinal();
        }

        return total / alunos.size();
    }

    public void exibirAlunosPos() {
        System.out.println("=".repeat(30));
        System.out.println("Apenas alunos pos:");

        for (Aluno aluno : alunos) {
            // Para saber se um objeto "É-UM", usamos instanceof para saber se é uma "instância de"
            if (aluno instanceof AlunoPos){
                System.out.println(aluno);
            }
        }

        System.out.println("=".repeat(30));
    }

    public Double calcularMediaTCC() {
        Double totalTcc = 0.0;
        Integer quantidadeTcc = 0;

        for (Aluno aluno : alunos) {
//            if (aluno instanceof AlunoPos) {
//                // cast
//                AlunoPos alunoPos = (AlunoPos) aluno;
//                totalTcc += alunoPos.getNotaTcc();
//                quantidadeTcc++;
//            }

            // Pattern matching
            if (aluno instanceof AlunoPos alunoPos){
                totalTcc += alunoPos.getNotaTcc();
                quantidadeTcc++;
            }
        }

        return totalTcc / quantidadeTcc;
    }
}
