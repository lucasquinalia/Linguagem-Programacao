package school.sptech.util;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.function.Executable;

public class EncapsulamentoUtil {

    /**
     * Confere que o método é public e o retorna, para ser usado antes de invocá-lo.
     */
    public static Method publico(Method metodo) {
        assertTrue(Modifier.isPublic(metodo.getModifiers()),
              String.format("O método %s deve ser public", metodo.getName()));
        return metodo;
    }

    /**
     * Confere que o construtor é public e o retorna, para ser usado antes de instanciar.
     */
    public static <T> Constructor<T> publico(Constructor<T> construtor) {
        assertTrue(Modifier.isPublic(construtor.getModifiers()),
              String.format("O construtor de %s deve ser public", construtor.getDeclaringClass().getSimpleName()));
        return construtor;
    }

    public static void assertPossuiAtributos(Class<?> clazz, String... nomes) {
        Stream<Executable> validacoes = Arrays.stream(nomes)
              .map(nome -> () -> assertDoesNotThrow(() -> clazz.getDeclaredField(nome),
                    String.format("%s deve possuir o atributo %s", clazz.getSimpleName(), nome)));

        assertAll(validacoes);
    }

    public static void assertAtributosPrivados(Class<?> clazz) {
        Field[] campos = clazz.getDeclaredFields();

        Stream<Executable> validacoes = Arrays.stream(campos)
              .filter(campo -> !campo.isSynthetic())
              .filter(campo -> !campo.isEnumConstant())
              .map(campo -> () -> assertTrue(Modifier.isPrivate(campo.getModifiers()),
                    String.format("%s deve ser privado", campo.getName())));

        assertAll(validacoes);
    }

    public static void assertApenasGetters(Class<?> clazz, String... ignorados) {
        java.util.List<String> listaIgnorados = Arrays.asList(ignorados);
        Field[] campos = Arrays.stream(clazz.getDeclaredFields())
              .filter(campo -> !campo.isSynthetic())
              .filter(campo -> !campo.isEnumConstant())
              .filter(campo -> !campo.getName().equals("$VALUES"))
              .filter(campo -> !listaIgnorados.contains(campo.getName()))
              .toArray(Field[]::new);

        Stream<Executable> validacoesGetter = Arrays.stream(campos)
              .map(campo -> () -> {
                  String getName = String.format("get%s", StringUtils.capitalize(campo.getName()));
                  assertDoesNotThrow(() -> {
                      Method getter = clazz.getDeclaredMethod(getName);
                      assertTrue(Modifier.isPublic(getter.getModifiers()),
                            String.format("Getter %s deve ser público", getName));
                  }, String.format("Deve possuir o getter %s", getName));
              });

        Stream<Executable> validacoesSetter = Arrays.stream(campos)
              .map(campo -> () -> {
                  String setName = String.format("set%s", StringUtils.capitalize(campo.getName()));
                  assertThrows(NoSuchMethodException.class,
                        () -> clazz.getDeclaredMethod(setName, campo.getType()),
                        String.format("%s não deve possuir setter", campo.getName()));
              });

        assertAll(Stream.concat(validacoesGetter, validacoesSetter));
    }

    public static void assertPossuiMetodo(Class<?> clazz, String nome, Class<?>... parametros) {
        assertDoesNotThrow(() -> clazz.getDeclaredMethod(nome, parametros),
              String.format("%s deve possuir o método %s", clazz.getSimpleName(), nome));
    }

    public static void assertTipoAtributo(Class<?> clazz, String nome, Class<?> tipo) {
        assertDoesNotThrow(() -> {
            Field campo = clazz.getDeclaredField(nome);
            org.junit.jupiter.api.Assertions.assertEquals(tipo, campo.getType(),
                  String.format("O atributo %s deve ser do tipo %s", nome, tipo.getSimpleName()));
        }, String.format("%s deve possuir o atributo %s", clazz.getSimpleName(), nome));
    }

    public static void assertRetorno(Class<?> clazz, Class<?> retorno, String nome, Class<?>... parametros) {
        assertDoesNotThrow(() -> {
            Method metodo = clazz.getDeclaredMethod(nome, parametros);
            org.junit.jupiter.api.Assertions.assertEquals(retorno, metodo.getReturnType(),
                  String.format("%s deve retornar %s", nome, retorno.getSimpleName()));
        }, String.format("%s deve possuir o método %s", clazz.getSimpleName(), nome));
    }

    public static void assertFinal(Class<?> clazz, String... nomes) {
        Stream<Executable> validacoes = Arrays.stream(nomes)
              .map(nome -> () -> assertDoesNotThrow(() -> {
                  Field campo = clazz.getDeclaredField(nome);
                  assertTrue(Modifier.isFinal(campo.getModifiers()), String.format("%s deve ser final", nome));
              }, String.format("%s deve possuir o atributo %s", clazz.getSimpleName(), nome)));

        assertAll(validacoes);
    }

    /**
     * Para cada atributo do objeto (inclusive os herdados) que tenha getter, confere se o getter
     * retorna o valor do atributo.
     */
    public static void assertGettersRetornamAtributos(Object objeto, String... ignorados) {
        java.util.List<String> listaIgnorados = Arrays.asList(ignorados);
        java.util.List<Executable> validacoes = new java.util.ArrayList<>();

        for (Class<?> clazz = objeto.getClass(); clazz != null && clazz != Object.class; clazz = clazz.getSuperclass()) {
            for (Field campo : clazz.getDeclaredFields()) {
                if (campo.isSynthetic() || Modifier.isStatic(campo.getModifiers())
                      || listaIgnorados.contains(campo.getName())) {
                    continue;
                }

                String getName = String.format("get%s", StringUtils.capitalize(campo.getName()));
                Method getter;
                try {
                    getter = objeto.getClass().getMethod(getName);
                } catch (NoSuchMethodException e) {
                    continue;
                }

                validacoes.add(() -> {
                    campo.trySetAccessible();
                    org.junit.jupiter.api.Assertions.assertEquals(campo.get(objeto), getter.invoke(objeto),
                          String.format("%s deve retornar o valor do atributo %s", getName, campo.getName()));
                });
            }
        }

        assertAll(validacoes.stream());
    }
}
