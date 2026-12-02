package school.sptech;

public class Main {

    public static void main(String[] args) {
        // final -> parecido com const do JavaScript
        //  é uma variável que não pode ser alterada
        final String nome = "Lucas";

        // Vai dar erro!
        // nome += " Silva";

        System.out.println(nome);

        ContaCorrente conta01 = new ContaCorrente("Bob", "123");
        conta01.depositar(100.0);
        conta01.sacar(50.0);
        System.out.println(conta01);

        ContaCorrente conta02 = new ContaCorrente("Ana", "124");
        ContaCorrente conta03 = new ContaCorrente("Carlos", "125");

        // Mostrar quantas contas correntes foram criadas
        System.out.println("Contas criadas: " + ContaCorrente.getQuantidade());

        dizerBomDia();
        // Exemplo: Math.pow()
        Double potenciacao = Math.pow(2.0, 2.0);
        Double pi = Math.PI;

        System.out.println(Calculadora.somar(10.0, 20.0));
    }

    public static void dizerBomDia() {
        System.out.println("Bom dia!");
    }
}