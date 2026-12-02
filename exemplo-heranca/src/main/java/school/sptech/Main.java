package school.sptech;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("04261001", "Bob");
        aluno1.setAc1(10.0);
        aluno1.setAc2(3.0);
        aluno1.setAc3(8.0);
        System.out.println(aluno1);

        System.out.println("Média final aluno 01: " + aluno1.calcularNotaFinal());

        AlunoPos alunoPos1 = new AlunoPos("04261002", "Ian");
        alunoPos1.setAc1(6.0);
        alunoPos1.setAc2(8.0);
        alunoPos1.setAc3(9.0);
        alunoPos1.setNotaTcc(6.5);
        System.out.println(alunoPos1);

        AlunoPos alunoPos2 = new AlunoPos("04261003", "Dan");
        alunoPos2.setAc1(6.0);
        alunoPos2.setAc2(8.0);
        alunoPos2.setAc3(9.0);
        alunoPos2.setNotaTcc(5.5);
        System.out.println(alunoPos2);

        System.out.println("Média final do aluno pos 01: " + alunoPos1.calcularNotaFinal());

        Faculdade faculdade = new Faculdade("SPTech");
        faculdade.martricular(aluno1);
        faculdade.martricular(alunoPos1);
        faculdade.martricular(alunoPos2);

        faculdade.exibirAlunos();
        System.out.println("Média da faculdade: " + faculdade.calcularMediaFaculdade());

        faculdade.exibirAlunosPos();

        System.out.println("Média de notas de TCC da faculdade: " + faculdade.calcularMediaTCC());
    }
}
