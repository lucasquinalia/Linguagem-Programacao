package school.sptech;

/**
 * <h2>Snippets de código</h2>
 *
 * Os trechos abaixo podem ser utilizados para facilitar a implementação.
 *
 * <h3>Iterar uma lista com for tradicional</h3>
 * <blockquote><pre>
 * for (int i = 0; i &lt; filmes.size(); i++) {
 *     Filme filme = filmes.get(i);
 *     System.out.println(filme);
 * }
 * </pre></blockquote>
 *
 * <h3>Iterar uma lista com enhanced for</h3>
 * <blockquote><pre>
 * for (Filme filme : filmes) {
 *     System.out.println(filme);
 * }
 * </pre></blockquote>
 *
 * <h3>Validar " " ou "" com o método isBlank()</h3>
 * <blockquote><pre>
 * if (nome.isBlank()) {
 *     System.out.println("Está vazio");
 * } else {
 *     System.out.println("Não está vazio");
 * }
 * </pre></blockquote>
 *
 * <h3>"Casting" de objetos dentro de uma lista</h3>
 * <blockquote><pre>
 * List&lt;Animal&gt; animais = new ArrayList&lt;&gt;();
 * animais.add(new Cachorro("Caramelo"));
 * animais.add(new Gato("Marrom"));
 *
 * Animal animal = animais.get(0);
 *
 * if (animal instanceof Cachorro) {
 *     Cachorro cachorro = (Cachorro) animal;
 *     cachorro.latir();
 * }
 *
 * // Casting com pattern variable
 * if (animal instanceof Cachorro cachorro) {
 *     cachorro.latir();
 * }
 * </pre></blockquote>
 *
 * <h3>Criar uma exception unchecked</h3>
 * <blockquote><pre>
 * public class SaldoInvalidoException extends RuntimeException {
 *
 *     public SaldoInvalidoException(String message) {
 *         super(message);
 *     }
 * }
 * </pre></blockquote>
 *
 * <h3>Criar uma exception checked</h3>
 * <blockquote><pre>
 * public class ContaBloqueadaException extends Exception {
 *
 *     public ContaBloqueadaException(String message) {
 *         super(message);
 *     }
 * }
 * </pre></blockquote>
 *
 * <h3>Comparar textos em ordem alfabética</h3>
 * <blockquote><pre>
 * if ("abacaxi".compareToIgnoreCase("Banana") &lt; 0) {
 *     System.out.println("Vem antes");
 * } else {
 *     System.out.println("Vem depois");
 * }
 * </pre></blockquote>
 *
 * <h3>Copiar uma lista (sem alterar a original)</h3>
 * <blockquote><pre>
 * List&lt;Filme&gt; copia = new ArrayList&lt;&gt;(filmes);
 * </pre></blockquote>
 */
public class Main {

    public static void main(String[] args) {

    }
}
