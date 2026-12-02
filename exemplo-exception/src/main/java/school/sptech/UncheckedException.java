package school.sptech;

import java.util.ArrayList;
import java.util.List;

// Exception é quando tem uma regra de negócio quebrada
// Unchecked: são exceptions não checadas
// ou seja. não sou obrigado a tratar
// elas herdam de RuntimeException
public class UncheckedException {

    public static void main(String[] args) {
        try {
            // NullPointerException
            String nome = "Bob";
            System.out.println("Nome lowerCase: " + nome.toLowerCase());

            // IndexOutOfBoundsException
            List<String> frutas = new ArrayList<>();
            frutas.get(10);
        } catch (RuntimeException e) {
            System.out.println("Houve uma exception");
            System.out.println("Mensagem: " + e.getMessage());
        }
//        catch (NullPointerException e) {
//            System.out.println("Nome não pode ser nulo");
//        } catch (IndexOutOfBoundsException e) {
//            System.out.println("Index inválido");
//            String mensagemException = e.getMessage();
//            System.out.println("Mensagem: " + mensagemException);
//            e.printStackTrace();
//        } catch (RuntimeException e) {
//            System.out.println("Houve uma exception");
//        }

        System.out.println("Continuando código...");
    }
}
