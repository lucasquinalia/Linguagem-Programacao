package school.sptech;

public class Plataforma {
    private String nome;
    private String empresa;

    public Plataforma(String nome, String empresa) {
        this.nome = nome;
        this.empresa = empresa;
    }

    public String getNome() {
        return nome;
    }

    public String getEmpresa() {
        return empresa;
    }

    @Override
    public String toString() {
        return "Plataforma{" +
                "nome='" + nome + '\'' +
                ", empresa='" + empresa + '\'' +
                '}';
    }
}
