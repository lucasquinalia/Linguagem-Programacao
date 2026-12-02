package school.sptech;

import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.VagaIndisponivelException;

public class Personal extends Plano implements Agendavel {

    private final String instrutor;
    private final Integer sessoesSemana;
    private Integer sessoesAgendadas;

    public Personal(String nome, Double precoBase, String instrutor, Integer sessoesSemana) {
        super(nome, precoBase);
        this.instrutor = instrutor;

        if (sessoesSemana == null || sessoesSemana <= 0) {
            throw new DadoInvalidoException();
        }

        this.sessoesSemana = sessoesSemana;
        this.sessoesAgendadas = 0;
    }

    @Override
    public Double calcularMensalidade() {
        return getPrecoBase() + (sessoesSemana * 50);
    }

    @Override
    public Integer getCapacidade() {
        return sessoesSemana;
    }

    @Override
    public Integer getVagasDisponiveis() {
        return getCapacidade() - sessoesAgendadas;
    }

    @Override
    public void reservarVaga() {
        if (getVagasDisponiveis() == 0) {
            throw new VagaIndisponivelException();
        }

        sessoesAgendadas++;
    }

    public String getInstrutor() {
        return instrutor;
    }

    public Integer getSessoesSemana() {
        return sessoesSemana;
    }

    public Integer getSessoesAgendadas() {
        return sessoesAgendadas;
    }
}
