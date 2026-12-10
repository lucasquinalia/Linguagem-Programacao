package school.sptech;

// T é algo genérico (de Type)
// T só aceita classes
public class ListaGenerica<T> {

    private T[] vetor;
    private int nroElem;

    public ListaGenerica(int capacidade) {
        this.vetor = (T[]) new Object[capacidade];
        this.nroElem = 0;
    }

    public void adicionar(T elemento) {
        if (nroElem == vetor.length) {
            System.out.println("Lista cheia");
            return;
        }

        vetor[nroElem] = elemento;
        nroElem++;
    }

    public Integer busca(T elemento) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] != null && vetor[i].equals(elemento)) {
                return i;
            }
        }

        return -1;
    }

    public Boolean removePeloIndice(int indice) {
        if (indice >= vetor.length || indice < 0 || vetor[indice] == null) {
            return false;
        }

        vetor[indice] = null;

        for (int i = indice; i < vetor.length; i++) {
            if (vetor[i] == null && i + 1 < vetor.length && vetor[i + 1] != null) {
                vetor[i] = vetor[i + 1];
                vetor[i + 1] = null;
            }
        }

        nroElem--;

        return true;
    }

    public Boolean removeElemento(T elemento) {
        int index = busca(elemento);

        if (index < 0) {
            return false;
        }

        removePeloIndice(index);

        return true;
    }

    @Override
    public String toString() {
        String retorno = "[";

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] != null) {
                if (i == 0) {
                    retorno += vetor[i].toString();
                } else {
                    retorno += ", " + vetor[i].toString();
                }
            }
        }

        retorno += "]";

        return retorno;
    }
}