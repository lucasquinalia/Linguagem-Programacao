package school.sptech;

public class Main {

    public static void main(String[] args) {
        int[] list = {10, 20, 30, 40, 50, 60, 70, 80};

        int result = BinarySearch.search(list, 80);
        if (result < 0) {
            System.out.println("Item não encontrado na lista.");
        } else {
            System.out.println("Item encontrado: " + list[result] + ", no índice " + result);
        }
    }
}
