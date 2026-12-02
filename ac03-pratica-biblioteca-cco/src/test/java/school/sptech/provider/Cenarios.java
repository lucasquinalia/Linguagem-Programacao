package school.sptech.provider;

import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

/**
 * Base dos providers: cada subclasse devolve os cenários de uma regra, já com o nome que aparece no
 * relatório de testes.
 */
public abstract class Cenarios implements ArgumentsProvider {

    protected abstract Stream<Arguments> cenarios() throws Exception;

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return cenarios();
    }

    protected static Arguments cenario(String nome, Object... argumentos) {
        return Arguments.argumentSet(nome, argumentos);
    }
}
