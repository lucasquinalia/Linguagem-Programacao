package school.sptech;

import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.VagaIndisponivelException;

public class Natacao extends Plano implements Agendavel {

    private final Turno turno;
    private final Integer raias;
    private final Integer alunosPorRaia;
    private Integer inscritos;

    public Natacao(String nome, Double precoBase, Turno turno, Integer raias, Integer alunosPorRaia) {
        super(nome, precoBase);
        this.turno = turno;

        if (raias == null || raias <= 0 ||
                alunosPorRaia == null || alunosPorRaia <= 0) {
            throw new DadoInvalidoException();
        }

        this.raias = raias;
        this.alunosPorRaia = alunosPorRaia;
        this.inscritos = 0;
    }


    @Override
    public Double calcularMensalidade() {
        if (turno.equals(Turno.MANHA)) {
            return getPrecoBase() * 0.9;
        } else if (turno.equals(Turno.NOITE)) {
            return getPrecoBase() * 1.15;
        }

        return getPrecoBase();
    }

    @Override
    public Integer getCapacidade() {
        return raias * alunosPorRaia;
    }

    @Override
    public Integer getVagasDisponiveis() {
        return getCapacidade() - inscritos;
    }

    @Override
    public void reservarVaga() {
        if (getVagasDisponiveis() == 0) {
            throw new VagaIndisponivelException();
        }

        inscritos++;
    }

    public Turno getTurno() {
        return turno;
    }

    public Integer getRaias() {
        return raias;
    }

    public Integer getAlunosPorRaia() {
        return alunosPorRaia;
    }

    public Integer getInscritos() {
        return inscritos;
    }
}
