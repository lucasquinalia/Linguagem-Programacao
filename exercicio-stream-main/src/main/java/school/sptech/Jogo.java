package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Jogo {
    private String nome;
    private Double preco;
    private List<Genero> generos;
    private List<Plataforma> plataformas;
    private String desenvolvedora;

    public Jogo(String nome, Double preco, List<Genero> generos, List<Plataforma> plataformas, String desenvolvedora) {
        this.nome = nome;
        this.preco = preco;
        this.generos = generos;
        this.plataformas = plataformas;
        this.desenvolvedora = desenvolvedora;
    }

    public void adicionarPlataforma(Plataforma plataforma) {
        return;
    }

    public Boolean ehExclusivo() {
        return null;
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    public List<Plataforma> getPlataformas() {
        return plataformas;
    }

    public String getDesenvolvedora() {
        return desenvolvedora;
    }

    @Override
    public String toString() {
        return "Jogo{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", generos=" + generos +
                ", plataformas=" + plataformas +
                ", desenvolvedora='" + desenvolvedora + '\'' +
                '}';
    }
}
