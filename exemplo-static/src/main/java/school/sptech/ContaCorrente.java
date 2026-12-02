package school.sptech;

public class ContaCorrente {

    // atributos de instância
    private String titular;
    private String numero;
    private Double saldo;

    // atributo de classe
    // Todos os objetos e classe ContaCorrente têm o mesmo valor de contador (quantidade)
    private static Integer quantidade = 0;

    // Constante no Java não é apenas "final" e sim, static + final
    // Padrão de nomenclatura: SCREAMING_CASE
    private static final Double VALOR_LIMITE_SAQUE = 1_000_000.0;

    public ContaCorrente(String titular, String numero) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0.0;
        quantidade++;
    }

    public void depositar(Double valor) {
        if (valor == null || valor <= 0.0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        saldo += valor;
        System.out.println("Depósito realizado com sucesso");
    }

    public void sacar(Double valor) {
        if (valor == null || valor <= 0.0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        if (valor > VALOR_LIMITE_SAQUE) {
            throw new IllegalArgumentException("Valor acima do limite");
        }

        if (valor > saldo) {
            throw new IllegalStateException("Saldo insuficiente");
        }

        saldo -= valor;
        System.out.println("Saque realizado com sucesso");
    }

    public String getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public Double getSaldo() {
        return saldo;
    }

    public static Integer getQuantidade() {
        // não posso acessar algo da instância dentro de algo da classe
        return quantidade;
    }

    @Override
    public String toString() {
        return "ContaCorrente{" +
                "titular='" + titular + '\'' +
                ", numero='" + numero + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
