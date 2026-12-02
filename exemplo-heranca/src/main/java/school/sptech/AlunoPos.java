package school.sptech;

// extends: palavra-chave para usar na herança (é um)
// AlunoPos é a classe filha ou subclasse
// Aluno é a classe pai ou superclasse
// Uma classe só pode herdar de apenas uma classe
public class AlunoPos extends Aluno {
    private Double notaTcc;

    public AlunoPos(String ra, String nome) {
        // super é uma palavra-chave que referencia a superclasse ou classe pai
        super(ra, nome);
        this.notaTcc = 0.0;
    }

    // Polimorfismo: mesmo método com formas diferentes
    // Sobrescrita: mesmo método (pai com filho) com comportamentos diferentes
    @Override // opcional
    public Double calcularNotaFinal() {
        return this.notaTcc * 0.4 +
                super.ac1 * 0.2 +
                super.ac2 * 0.2 +
                super.ac3 * 0.2;
    }

    public Double getNotaTcc() {
        return notaTcc;
    }

    public void setNotaTcc(Double notaTcc) {
        this.notaTcc = notaTcc;
    }

    @Override
    public String toString() {
        return "AlunoPos{" +
                "notaTcc=" + notaTcc +
                "} " + super.toString();
    }
}
