package school.sptech;

import java.util.List;

public class Dlc extends Jogo {
    private String conteudo;

    public Dlc(String nome, Double preco, List<Genero> generos, List<Plataforma> plataformas, String desenvolvedora, String conteudo) {
        super(nome, preco, generos, plataformas, desenvolvedora);
        this.conteudo = conteudo;
    }

    public String getConteudo() {
        return conteudo;
    }

    @Override
    public String toString() {
        return "Dlc{" +
                "conteudo='" + conteudo + '\'' +
                "} " + super.toString();
    }
}
