package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class ExemploStreamObjeto {

    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("Ana", 8.0));
        alunos.add(new Aluno("Bob", 5.0));

        List<Aluno> alunosAcimaMedia = alunos.stream()
                .filter(alunoDaVez -> alunoDaVez.getNota() >= 6)
                .toList();
        System.out.println(alunosAcimaMedia);

        Double media = alunos.stream()
                .mapToDouble(Aluno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("Média: " + media);

        Double soma = alunos.stream()
                .mapToDouble(Aluno::getNota)
                .sum();
        System.out.println("Soma: " + soma);
    }
}
