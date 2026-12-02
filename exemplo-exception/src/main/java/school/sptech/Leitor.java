package school.sptech;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Leitor {

    public void ler() throws FileNotFoundException {
        FileInputStream fileInputStream = new FileInputStream("texto.txt");
//        try {
//            FileInputStream fileInputStream = new FileInputStream("texto.txt");
//        } catch (FileNotFoundException e) {
//            System.out.println("Arquivo não encontrado");
//        }
    }
}
