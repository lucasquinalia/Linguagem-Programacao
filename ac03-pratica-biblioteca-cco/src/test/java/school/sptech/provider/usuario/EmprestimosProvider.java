package school.sptech.provider.usuario;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.Cenarios;

public class EmprestimosProvider {

    // usuário, item, lista esperada
    public static class Adicionar extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object hobbit = ItemFactory.livro("O Hobbit", 50.0, "FANTASIA");
            Object toyStory = ItemFactory.filme("Toy Story", 20.0, 81);

            return Stream.of(
                  cenario("Usuário sem empréstimos: deve ficar só com O Hobbit",
                        UsuarioFactory.build("Carla"), hobbit, List.of(hobbit)),
                  cenario("Usuário com O Hobbit: deve adicionar Toy Story no final",
                        UsuarioFactory.build("Ana", List.of(hobbit)), toyStory, List.of(hobbit, toyStory))
            );
        }
    }
}
