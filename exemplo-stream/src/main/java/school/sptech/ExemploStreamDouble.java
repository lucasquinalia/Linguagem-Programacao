package school.sptech;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExemploStreamDouble {

    public static void main(String[] args) {

        List<Double> numeros = new ArrayList<>();
        numeros.add(10.0);
        numeros.add(5.0);
        numeros.add(20.0);

        // FindFirst: achar o primeiro
        Optional<Double> numeroEncontrado = numeros.stream()
                .filter(numeroDaVez -> numeroDaVez < 10.0)
                .findFirst();

        if (numeroEncontrado.isPresent()) {
            System.out.println("Primeiro número encontrado: " + numeroEncontrado.get());
        } else {
            System.out.println("Número não encontrado");
        }

        // Sum: somar
        Double total = numeros.stream()
                .reduce((a, b) -> a + b)
                .orElse(0.0);
        System.out.println(total);
    }
}
