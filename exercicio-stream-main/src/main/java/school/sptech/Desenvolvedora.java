package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Desenvolvedora {
    private String nome;
    private Integer quantidade;

    public Desenvolvedora(String nome) {
        this.nome = nome;
        this.quantidade = 1;
    }

    public static List<String> converterParaString(List<Desenvolvedora> lista) {
        List<String> listaConvertida = new ArrayList<>();

        lista.stream()
                .forEach(desenvolvedora -> listaConvertida.add(desenvolvedora.getNome()));

        return listaConvertida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Desenvolvedora{" +
                "nome='" + nome + '\'' +
                ", quantidade=" + quantidade +
                '}';
    }
}
