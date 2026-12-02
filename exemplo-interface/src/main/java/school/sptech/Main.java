package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main( String[] args ) {
        Servico servico01 = new Servico("Arrumar PC", 2000.0);
        Tributavel tributavel02 = new Perfume("Valentino", 1000.00, "Ambar");

        List<String> nomes = new ArrayList<>();

        CalculadoraTributo calculadora = new CalculadoraTributo();

        calculadora.adicionarTributavel(servico01);
        calculadora.adicionarTributavel(tributavel02);

        Double precoFinal = calculadora.calcularTributoFinal();
        System.out.printf("Preco final - " + precoFinal);

        Validador validador = new Validador();
        validador.adicionarValidavel(servico01);
    }
}
