package school.sptech;

import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.VagaIndisponivelException;

public class AvaliacaoFisica implements Agendavel {

    private final String nome;
    private final String profissional;
    private final Double preco;
    private final Integer limiteDiario;
    private Integer agendadas;

    public AvaliacaoFisica(String nome, String profissional, Double preco, Integer limiteDiario) {
        this.nome = nome;
        this.profissional = profissional;
        this.preco = preco;

        if (limiteDiario == null || limiteDiario <= 0) {
            throw new DadoInvalidoException();
        }

        this.limiteDiario = limiteDiario;
        this.agendadas = 0;
    }

    @Override
    public Integer getCapacidade() {
        return limiteDiario;
    }

    @Override
    public Integer getVagasDisponiveis() {
        return limiteDiario - agendadas;
    }

    @Override
    public void reservarVaga() {
        if (getVagasDisponiveis() == 0) {
            throw new VagaIndisponivelException();
        }

        agendadas++;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public String getProfissional() {
        return profissional;
    }

    public Double getPreco() {
        return preco;
    }

    public Integer getLimiteDiario() {
        return limiteDiario;
    }

    public Integer getAgendadas() {
        return agendadas;
    }
}
