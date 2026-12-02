package school.sptech;

import java.io.FileNotFoundException;

// Checked Exception: preciso tratar (sou obrigado)
// Se não tratar, dá erro de compilação!
// Herdam de Exception
public class CheckedException {

    public static void main(String[] args) {
        try {
            Leitor leitor = new Leitor();
            leitor.ler();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado");
        }
    }
}
