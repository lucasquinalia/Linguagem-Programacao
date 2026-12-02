package school.sptech.provider.biblioteca;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.factory.BibliotecaFactory;
import school.sptech.factory.ItemFactory;
import school.sptech.factory.UsuarioFactory;
import school.sptech.provider.BibliotecaFixture;
import school.sptech.provider.Cenarios;

public class CadastrarUsuarioProvider {

    // biblioteca, usuário, lista esperada
    public static class Cadastra extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            Object ana = UsuarioFactory.build("Ana");
            Object bruno = UsuarioFactory.build("Bruno");

            return Stream.of(
                  cenario("Biblioteca sem usuários: deve ficar só com a Ana", BibliotecaFactory.build(List.of()), ana, List.of(ana)),
                  cenario("Biblioteca com a Ana: deve adicionar o Bruno no final",
                        BibliotecaFactory.build("Biblioteca SPTech", List.of(), List.of(ana)), bruno, List.of(ana, bruno))
            );
        }
    }
}
