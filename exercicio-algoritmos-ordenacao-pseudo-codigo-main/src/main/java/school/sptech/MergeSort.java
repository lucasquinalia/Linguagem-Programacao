package school.sptech;

import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {
        mergeSort(new int[]{3, -1, 0, -5, 2});
    }

    public static void mergeSort(int[] v) {
        int size = v.length / 2;

        int[] l = new int[size];
        int[] r = new int[v.length - size];

        int pointer = 0;

        for (int i = 0; i < l.length; i++) {
            l[i] = v[pointer];
            pointer++;
        }

        for (int i = 0; i < r.length; i++) {
            r[i] = v[pointer];
            pointer++;
        }
    }
}
