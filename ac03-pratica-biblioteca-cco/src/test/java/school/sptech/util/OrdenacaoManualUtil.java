package school.sptech.util;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.Type;

/**
 * Verifica, pelo bytecode compilado, se um método de ordenação (e os métodos do projeto que ele
 * chama) usa alguma ordenação pronta do Java: Collections.sort, List.sort, Arrays.sort,
 * Stream.sorted, Comparator, TreeSet, TreeMap ou PriorityQueue.
 */
public class OrdenacaoManualUtil {

    private static final String PACOTE_DO_PROJETO = "school/sptech/";

    private static final Set<String> CLASSES_PROIBIDAS = Set.of(
          "java/util/Comparator", "java/util/TreeSet", "java/util/TreeMap", "java/util/PriorityQueue");

    public static void assertOrdenacaoManual(Class<?> clazz, String nomeMetodo) {
        List<String> encontrados = buscarOrdenacaoPronta(clazz, nomeMetodo);

        assertTrue(encontrados.isEmpty(), String.format(
              "%s não pode usar Collections.sort, List.sort, Comparator ou stream().sorted(): a ordenação "
                    + "deve ser feita manualmente (encontrado: %s)", nomeMetodo, String.join(", ", encontrados)));
    }

    public static List<String> buscarOrdenacaoPronta(Class<?> clazz, String nomeMetodo) {
        Set<String> encontrados = new LinkedHashSet<>();
        Set<String> visitados = new HashSet<>();
        Deque<String[]> pendentes = new ArrayDeque<>();

        String dono = Type.getInternalName(clazz);
        for (String descritor : descritores(dono, nomeMetodo)) {
            pendentes.push(new String[]{dono, nomeMetodo, descritor});
        }

        while (!pendentes.isEmpty()) {
            String[] atual = pendentes.pop();
            if (!visitados.add(String.join("#", atual))) {
                continue;
            }

            visitar(atual[0], atual[1], atual[2], encontrados, pendentes);
        }

        return new ArrayList<>(encontrados);
    }

    private static List<String> descritores(String dono, String nomeMetodo) {
        List<String> descritores = new ArrayList<>();
        ClassReader leitor = leitor(dono);

        if (leitor != null) {
            leitor.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override
                public MethodVisitor visitMethod(int acesso, String nome, String descritor, String assinatura,
                      String[] excecoes) {
                    if (nome.equals(nomeMetodo)) {
                        descritores.add(descritor);
                    }
                    return null;
                }
            }, ClassReader.SKIP_DEBUG);
        }

        return descritores;
    }

    private static void visitar(String dono, String nomeMetodo, String descritorMetodo, Set<String> encontrados,
          Deque<String[]> pendentes) {
        ClassReader leitor = leitor(dono);
        if (leitor == null) {
            return;
        }

        leitor.accept(new ClassVisitor(Opcodes.ASM9) {
            @Override
            public MethodVisitor visitMethod(int acesso, String nome, String descritor, String assinatura,
                  String[] excecoes) {
                if (!nome.equals(nomeMetodo) || !descritor.equals(descritorMetodo)) {
                    return null;
                }

                return new MethodVisitor(Opcodes.ASM9) {
                    @Override
                    public void visitMethodInsn(int opcode, String donoChamado, String nomeChamado,
                          String descritorChamado, boolean interfaceChamada) {
                        verificarChamada(donoChamado, nomeChamado, descritorChamado, encontrados, pendentes);
                    }

                    @Override
                    public void visitTypeInsn(int opcode, String tipo) {
                        verificarTipo(tipo, encontrados);
                    }

                    @Override
                    public void visitInvokeDynamicInsn(String nomeChamado, String descritorChamado, Handle bootstrap,
                          Object... argumentos) {
                        verificarTipo(Type.getReturnType(descritorChamado).getInternalName(), encontrados);

                        for (Object argumento : argumentos) {
                            if (argumento instanceof Handle handle) {
                                verificarChamada(handle.getOwner(), handle.getName(), handle.getDesc(), encontrados,
                                      pendentes);
                            }
                        }
                    }
                };
            }
        }, ClassReader.SKIP_DEBUG);
    }

    private static void verificarChamada(String dono, String nome, String descritor, Set<String> encontrados,
          Deque<String[]> pendentes) {
        String chamada = dono.replace('/', '.') + "." + nome;

        boolean sortDeLista = dono.startsWith("java/util/") && (nome.equals("sort") || nome.equals("parallelSort"));
        boolean sortedDeStream = dono.startsWith("java/util/stream/") && nome.equals("sorted");

        if (sortDeLista || sortedDeStream || CLASSES_PROIBIDAS.contains(dono)) {
            encontrados.add(chamada);
        } else if (dono.startsWith(PACOTE_DO_PROJETO)) {
            pendentes.push(new String[]{dono, nome, descritor});
        }
    }

    private static void verificarTipo(String tipo, Set<String> encontrados) {
        if (CLASSES_PROIBIDAS.contains(tipo)) {
            encontrados.add(tipo.replace('/', '.'));
        } else if (tipo.startsWith(PACOTE_DO_PROJETO) && implementaComparator(tipo)) {
            encontrados.add(tipo.replace('/', '.') + " (implementa Comparator)");
        }
    }

    private static boolean implementaComparator(String tipo) {
        ClassReader leitor = leitor(tipo);
        return leitor != null && List.of(leitor.getInterfaces()).contains("java/util/Comparator");
    }

    private static ClassReader leitor(String nomeInterno) {
        try (InputStream entrada = OrdenacaoManualUtil.class.getClassLoader()
              .getResourceAsStream(nomeInterno + ".class")) {
            return entrada == null ? null : new ClassReader(entrada);
        } catch (IOException e) {
            fail("Não foi possível ler " + nomeInterno + ".class: " + e.getMessage());
            return null;
        }
    }
}
