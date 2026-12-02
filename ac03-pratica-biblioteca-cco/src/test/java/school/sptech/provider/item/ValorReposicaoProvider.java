package school.sptech.provider.item;

import java.util.stream.Stream;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.implementation.FixedValue;
import net.bytebuddy.matcher.ElementMatchers;
import org.junit.jupiter.params.provider.Arguments;
import school.sptech.Item;
import school.sptech.provider.Cenarios;
import school.sptech.util.ObjectFieldBuilder;

public class ValorReposicaoProvider {

    /**
     * Cria uma subclasse de Item cujo preço final é fixo, para testar o valor de reposição sem depender
     * de Livro, Filme ou Revista. O preço base é diferente do preço final de propósito.
     */
    static Object item(Integer ano, Double precoFinal) throws ReflectiveOperationException {
        Class<? extends Item> subclasse = new ByteBuddy()
              .subclass(Item.class)
              .method(ElementMatchers.named("calcularPrecoFinal")).intercept(FixedValue.value(precoFinal))
              .make()
              .load(Item.class.getClassLoader(), ClassLoadingStrategy.Default.INJECTION)
              .getLoaded();

        return new ObjectFieldBuilder<>(subclasse)
              .with("titulo", "Item de teste")
              .with("ano", ano)
              .with("precoBase", precoFinal + 7.0)
              .build();
    }

    // item, valor de reposição esperado
    public static class Comum extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("Item de 2019 com preço final 30.00: deve retornar 90.00", item(2019, 30.0), 90.0),
                  cenario("Item de 2011 com preço final 48.00: deve retornar 144.00", item(2011, 48.0), 144.0),
                  cenario("Item de 1950 com preço final 20.00: deve retornar 60.00", item(1950, 20.0), 60.0)
            );
        }
    }

    public static class Raro extends Cenarios {

        @Override
        protected Stream<Arguments> cenarios() throws Exception {
            return Stream.of(
                  cenario("Item de 1900 com preço final 36.00: deve retornar 180.00", item(1900, 36.0), 180.0),
                  cenario("Item de 1940 com preço final 33.00: deve retornar 165.00", item(1940, 33.0), 165.0),
                  cenario("Item de 1949 com preço final 20.00: deve retornar 100.00", item(1949, 20.0), 100.0)
            );
        }
    }
}
