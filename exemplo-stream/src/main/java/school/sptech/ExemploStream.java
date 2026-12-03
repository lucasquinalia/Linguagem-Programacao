package school.sptech;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExemploStream {

    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        nomes.add("Rafael");
        nomes.add("Ana");
        nomes.add("Ana");
        nomes.add("Adrian");
        nomes.add("João");
        nomes.add("Lucas");

        // Filter: filtra elementos
        List<String> nomesComA = nomes.stream()
                .filter(nomeDaVez -> nomeDaVez.startsWith("A"))
                .toList();
        System.out.println(nomesComA);

        // Map: transformar os dados
        List<String> nomesUpper = nomes.stream()
                // .map(nomeDaVez -> nomeDaVez.toUpperCase()
                .map(String::toUpperCase)
                .toList();
        System.out.println(nomesUpper);

        // AnyMatch: algum dá match?
        Boolean temJ = nomes.stream()
                .anyMatch(nomeDaVez -> nomeDaVez.startsWith("J"));
        System.out.println("Algum começa com J? " + temJ);

        // AllMatch: todos dão match?
        Boolean todosMaisTresLetras = nomes.stream()
                .allMatch(nomeDaVez -> nomeDaVez.length() >= 3);
        System.out.println("Todos tem pelo menos 3 letras? " + todosMaisTresLetras);

        // Distinct: sem duplicatas
        List<String> nomesUnicos = nomes.stream()
                .distinct()
                .toList();
        System.out.println(nomesUnicos);

        // Nomes lower case apenas que começam com "A"
        List<String> nomesLower = nomes.stream()
                .filter(nome -> nome.startsWith("A"))
                .map(String::toLowerCase)
                .toList();
        System.out.println(nomesLower);

        // Sort: ordenar
        List<String> nomesOrdenados = nomes.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(nomesOrdenados);
    }
}
