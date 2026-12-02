package school.sptech;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            System.out.println("Olá, Eduardo Verri! Como vai?");
            System.out.println("Este é um log gerado pelo .jar!");
            System.out.println("Recomendo que você execute a outra imagem, pois o app é muito mais interessante.");
            System.out.println();

            Thread.sleep(5000);
        }
    }
}
