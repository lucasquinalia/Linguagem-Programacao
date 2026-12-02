package school.sptech;

public class Aluno {
    // protected: somente o mesmo pacote ou subclasses podem acessar
    private String ra;
    private String nome;
    protected Double ac1;
    protected Double ac2;
    protected Double ac3;

    public Aluno(String ra, String nome) {
        this.ra = ra;
        this.nome = nome;
    }

    public Double calcularNotaFinal() {
        return ac1 * 0.25 + ac2 * 0.35 + ac3 * 0.4;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getAc1() {
        return ac1;
    }

    public void setAc1(Double ac1) {
        this.ac1 = ac1;
    }

    public Double getAc2() {
        return ac2;
    }

    public void setAc2(Double ac2) {
        this.ac2 = ac2;
    }

    public Double getAc3() {
        return ac3;
    }

    public void setAc3(Double ac3) {
        this.ac3 = ac3;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "ra='" + ra + '\'' +
                ", nome='" + nome + '\'' +
                ", ac1=" + ac1 +
                ", ac2=" + ac2 +
                ", ac3=" + ac3 +
                '}';
    }
}
