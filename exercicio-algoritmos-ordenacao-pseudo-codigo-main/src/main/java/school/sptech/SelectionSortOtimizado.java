package school.sptech;

public class SelectionSortOtimizado {

    public void selectionSortOtimizado(int[] v) {
        for (int i = 0; i < v.length; i++) {
            int indexMenor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[indexMenor]) {
                    indexMenor = j;
                }
            }
            int aux = v[indexMenor];
            v[indexMenor] = v[i];
            v[i] = aux;
        }
    }
}
