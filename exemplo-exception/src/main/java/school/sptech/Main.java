package school.sptech;

import school.sptech.exceptions.AlunoInvalidoException;
import school.sptech.exceptions.DocumentoInvalidoException;
import school.sptech.exceptions.NotaInvalidaException;

public class Main {

    public static void main(String[] args) {
        try {
            Aluno aluno1 = new Aluno(null, null);
            System.out.println(aluno1);
        } catch (AlunoInvalidoException e) {
            System.out.println("Aluno inválido");
            System.out.println("Mensagem: " + e.getMessage());
        }

        try {
            Aluno aluno2 = new Aluno("Lucas", "123");
            aluno2.calcularNotaFinal();
        } catch (AlunoInvalidoException e) {
            System.out.println("Aluno inválido");
            System.out.println("Mensagem: " + e.getMessage());
        } catch (NotaInvalidaException e) {
            System.out.println("Notas inválidas");
            System.out.println("Mensagem: " + e.getMessage());
        }

        try {
            Aluno aluno3 = new Aluno("Lucas", "123");
            System.out.println(aluno3.getDocumento());
            //aluno3.atualizarDocumento("12345678912");
            //System.out.println(aluno3.getDocumento());
        } catch (AlunoInvalidoException e) {
            System.out.println("Aluno inválido");
            System.out.println("Mensagem: " + e.getMessage());
        } catch (DocumentoInvalidoException e) {
            System.out.println("Novo documento inválido");
            System.out.println("Mensagem: " + e.getMessage());
        }

        System.out.println("Continuando...");
    }
}
