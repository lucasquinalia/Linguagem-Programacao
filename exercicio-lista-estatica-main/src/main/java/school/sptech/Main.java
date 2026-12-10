package school.sptech;

public class Main {

  public static void main(String[] args) {
      ListaEstatica lista = new ListaEstatica(10);
      lista.adicionar(10);
      lista.adicionar(20);
      System.out.println(lista);

      ListaGenerica<Integer> listaGenericaInteger = new ListaGenerica<>(10);
      listaGenericaInteger.adicionar(10);
      listaGenericaInteger.adicionar(20);
      System.out.println(listaGenericaInteger);

      ListaGenerica<String> listaGenericaString = new ListaGenerica<>(10);
      listaGenericaString.adicionar("Teste");
      listaGenericaString.adicionar("String");
      System.out.println(listaGenericaString);
  }
}