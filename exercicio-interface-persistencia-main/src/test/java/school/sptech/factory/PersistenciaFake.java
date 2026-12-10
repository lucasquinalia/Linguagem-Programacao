package school.sptech.factory;

import static net.bytebuddy.matcher.ElementMatchers.named;

import java.util.ArrayList;
import java.util.List;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.implementation.MethodDelegation;
import net.bytebuddy.implementation.bind.annotation.Argument;
import net.bytebuddy.implementation.bind.annotation.RuntimeType;
import org.objenesis.ObjenesisStd;
import school.sptech.persistencia.ProdutoPersistencia;

/**
 * Implementação falsa de {@link ProdutoPersistencia}, criada via ByteBuddy, que guarda os produtos
 * em memória. Assim os testes da Loja não dependem do banco nem do CSV.
 */
public class PersistenciaFake {

    public static class Armazenamento {

        private final List<Object> produtos;
        private final List<Object> salvos = new ArrayList<>();

        public Armazenamento(List<?> produtosIniciais) {
            this.produtos = new ArrayList<>(produtosIniciais);
        }

        @RuntimeType
        public void salvar(@Argument(0) Object produto) {
            produtos.add(produto);
            salvos.add(produto);
        }

        @RuntimeType
        public List<Object> listar() {
            return new ArrayList<>(produtos);
        }

        public List<Object> getSalvos() {
            return salvos;
        }
    }

    public static Object build(Armazenamento armazenamento) {
        Class<?> tipo = new ByteBuddy()
              .subclass(Object.class)
              .implement(ProdutoPersistencia.class)
              .method(named("salvar"))
              .intercept(MethodDelegation.withDefaultConfiguration()
                    .filter(named("salvar")).to(armazenamento))
              .method(named("listar"))
              .intercept(MethodDelegation.withDefaultConfiguration()
                    .filter(named("listar")).to(armazenamento))
              .make()
              .load(ProdutoPersistencia.class.getClassLoader(), ClassLoadingStrategy.Default.INJECTION)
              .getLoaded();

        return new ObjenesisStd().newInstance(tipo);
    }

    public static Object build(List<?> produtosIniciais) {
        return build(new Armazenamento(produtosIniciais));
    }
}
