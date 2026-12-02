package school.sptech.provider;

import java.util.List;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;

/**
 * Mesmo cenário dos exemplos do README.
 *
 * <pre>
 * Item              Tipo     Preço base  Preço final  Emprestado  Total de empréstimos
 * O Hobbit          Livro    50.00       50.00        não         3   (FANTASIA, Tolkien)
 * Dom Casmurro      Livro    40.00       36.00        sim (Ana)   1   (ROMANCE, Machado de Assis)
 * Steve Jobs        Livro    60.00       48.00        não         0   (BIOGRAFIA, Walter Isaacson)
 * Interestelar      Filme    30.00       33.00        não         3   (169 min, 2 cópias, nenhuma emprestada)
 * Toy Story         Filme    20.00       20.00        sim (Bruno) 5   (81 min, 1 cópia, emprestada)
 * Revista Galileu   Revista  30.00       30.00        -           -
 *
 * Usuário  Empréstimos
 * Ana      Dom Casmurro
 * Bruno    Toy Story
 * Carla    -
 * </pre>
 */
public class BibliotecaFixture {

    public final Object hobbit;
    public final Object domCasmurro;
    public final Object steveJobs;
    public final Object interestelar;
    public final Object toyStory;
    public final Object galileu;

    public final Object ana;
    public final Object bruno;
    public final Object carla;

    public final Object biblioteca;

    public BibliotecaFixture() throws ReflectiveOperationException {
        hobbit = ItemFactory.livro("O Hobbit", 1937, 50.0, "J.R.R. Tolkien", "FANTASIA", false, 3);
        domCasmurro = ItemFactory.livro("Dom Casmurro", 1900, 40.0, "Machado de Assis", "ROMANCE", true, 1);
        steveJobs = ItemFactory.livro("Steve Jobs", 2011, 60.0, "Walter Isaacson", "BIOGRAFIA", false, 0);
        interestelar = ItemFactory.filme("Interestelar", 2014, 30.0, "Christopher Nolan", 169, 2, 0, 3);
        toyStory = ItemFactory.filme("Toy Story", 1995, 20.0, "John Lasseter", 81, 1, 1, 5);
        galileu = ItemFactory.revista("Revista Galileu", 2020, 30.0, 301);

        ana = UsuarioFactory.build("Ana", List.of(domCasmurro));
        bruno = UsuarioFactory.build("Bruno", List.of(toyStory));
        carla = UsuarioFactory.build("Carla");

        biblioteca = BibliotecaFactory.build("Biblioteca SPTech", itens(), List.of(ana, bruno, carla));
    }

    public List<Object> itens() {
        return List.of(hobbit, domCasmurro, steveJobs, interestelar, toyStory, galileu);
    }
}
