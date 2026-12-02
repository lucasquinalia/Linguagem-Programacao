package school.sptech.provider.biblioteca;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.BibliotecaFixture;
import school.sptech.provider.Cenarios;

public class OrdenarPorPrecoFinalProvider {

    // biblioteca, esperado
    public static class Ordena extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            BibliotecaFixture f = new BibliotecaFixture();

            Object caro = ItemFactory.livro("Caro", 90.0, "TERROR");
            Object medio = ItemFactory.revista("Médio", 2020, 62.5, 2);
            Object barato = ItemFactory.filme("Barato", 10.0, 90);

            return Stream.of(
                  cenario("Acervo completo: Toy Story (20), Revista Galileu (30), Interestelar (33), Dom Casmurro (36), Steve Jobs (48), O Hobbit (50)",
                        f.biblioteca, List.of(f.toyStory, f.galileu, f.interestelar, f.domCasmurro, f.steveJobs, f.hobbit)),
                  cenario("Caro (90), Médio (62.50) e Barato (10) nessa ordem: deve inverter a ordem",
                        BibliotecaFactory.build(List.of(caro, medio, barato)), List.of(barato, medio, caro))
            );
        }
    }

    public static class PrecoFinal extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object biografia = ItemFactory.livro("Biografia", 55.0, "BIOGRAFIA");
            Object fantasia = ItemFactory.livro("Fantasia", 50.0, "FANTASIA");
            Object filmeLongo = ItemFactory.filme("Filme Longo", 42.0, 150);

            Object revistaAntiga = ItemFactory.revista("Revista Antiga", 2010, 25.0, 10);
            Object jobs = ItemFactory.livro("Steve Jobs", 30.0, "BIOGRAFIA");
            Object up = ItemFactory.filme("Up: Altas Aventuras", 22.0, 100);

            return Stream.of(
                  cenario("Preço base 50, 42 e 55, mas preço final 50, 46.20 e 44: deve retornar Biografia, Filme Longo, Fantasia",
                        BibliotecaFactory.build(List.of(fantasia, filmeLongo, biografia)), List.of(biografia, filmeLongo, fantasia)),
                  cenario("Preço base 25, 30 e 22, mas preço final 25, 24 e 22: deve retornar Up, Steve Jobs, Revista Antiga",
                        BibliotecaFactory.build(List.of(revistaAntiga, jobs, up)), List.of(up, jobs, revistaAntiga))
            );
        }
    }
}
