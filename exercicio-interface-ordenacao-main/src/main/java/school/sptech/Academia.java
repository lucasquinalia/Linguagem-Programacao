package school.sptech;

import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.NaoEncontradoException;
import school.sptech.exception.VagaIndisponivelException;

import java.util.ArrayList;
import java.util.List;

public class Academia {

    private final String nome;
    private final List<Plano> planos;
    private final List<Aluno> alunos;
    private final List<AvaliacaoFisica> avaliacoes;

    public Academia(String nome) {
        this.nome = nome;
        this.planos = new ArrayList<>();
        this.alunos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }

    public void adicionarPlano(Plano plano) {
        if (plano == null) {
            throw new DadoInvalidoException();
        }

        for (Plano planoAtual : planos) {
            if (planoAtual.getNome().equalsIgnoreCase(plano.getNome())) {
                throw new DadoInvalidoException();
            }
        }

        planos.add(plano);
    }

    public void adicionarAvaliacao(AvaliacaoFisica avaliacao) {
        if (avaliacao == null) {
            throw new DadoInvalidoException();
        }

        for (AvaliacaoFisica avaliacaoAtual : avaliacoes) {
            if (avaliacaoAtual.getNome().equalsIgnoreCase(avaliacao.getNome())) {
                throw new DadoInvalidoException();
            }
        }

        avaliacoes.add(avaliacao);
    }

    public void cadastrarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new DadoInvalidoException();
        }

        for (Aluno alunoAtual : alunos) {
            if (alunoAtual.getNome().equalsIgnoreCase(aluno.getNome())) {
                throw new DadoInvalidoException();
            }
        }

        alunos.add(aluno);
    }

    public void matricular(String nomeAluno, String nomePlano) {
        Aluno aluno = null;
        Plano plano = null;

        for (Aluno alunoAtual : alunos) {
            if (alunoAtual.getNome().equalsIgnoreCase(nomeAluno)) {
                aluno = alunoAtual;
            }
        }

        for (Plano planoAtual : planos) {
            if (planoAtual.getNome().equalsIgnoreCase(nomePlano)) {
                plano = planoAtual;
            }
        }

        if (aluno == null || plano == null) {
            throw new NaoEncontradoException();
        }

        aluno.matricular(plano);
    }

    public void agendar(String nomeAluno, Agendavel agendavel) {
        if (agendavel == null) {
            throw new DadoInvalidoException();
        }

        Aluno aluno = null;

        for (Aluno alunoAtual : alunos) {
            if (alunoAtual.getNome().equalsIgnoreCase(nomeAluno)) {
                aluno = alunoAtual;
            }
        }

        if (aluno == null) {
            throw new NaoEncontradoException();
        }

        for (Agendavel agendamento : aluno.getAgendamentos()) {
            if (agendamento.equals(agendavel)) {
                throw new DadoInvalidoException();
            }
        }

        if (agendavel.getVagasDisponiveis() == 0) {
            throw new VagaIndisponivelException();
        }

        aluno.adicionarAgendamento(agendavel);
    }

    public List<Plano> buscarPlanos(String texto) {
        List<Plano> planosBuscados = new ArrayList<>();

        if (texto == null) {
            return planosBuscados;
        }

        for (Plano plano : planos) {
            if (plano.getNome().toLowerCase().contains(texto.toLowerCase())) {
                planosBuscados.add(plano);
            }
        }

        return planosBuscados;
    }

    public Double calcularFaturamentoMensal() {
        Double soma = 0.0;

        if (alunos.isEmpty()) {
            return soma;
        }

        for (Aluno aluno : alunos) {
            if (aluno.getPlano() != null) {
                soma += aluno.getPlano().calcularMensalidade();
            }
        }

        return soma;
    }

    public List<Agendavel> buscarAgendaveisComVagas() {
        List<Agendavel> agendaveisBuscados = new ArrayList<>();

        for (Plano plano : planos) {
            if (plano instanceof Agendavel) {
                Agendavel planoAgendavel = (Agendavel) plano;

                if (planoAgendavel.getVagasDisponiveis() > 0) {
                    agendaveisBuscados.add(planoAgendavel);
                }
            }
        }

        for (AvaliacaoFisica avaliacao : avaliacoes) {
            if (avaliacao.getVagasDisponiveis() > 0) {
                agendaveisBuscados.add(avaliacao);
            }
        }

        return agendaveisBuscados;
    }

    public List<String> getNomesAlunosOrdenados() {
        List<String> nomes = new ArrayList<>();

        for (Aluno aluno : alunos) {
            nomes.add(aluno.getNome());
        }

        for (int i = 1; i < nomes.size(); i++) {
            String alunoX = nomes.get(i);
            Integer j = i - 1;

            while (j >= 0 && nomes.get(j).compareTo(alunoX) > 0) {
                nomes.set(j + 1, nomes.get(j));
                j--;
            }

            nomes.set(j + 1, alunoX);
        }

        return nomes;
    }

    public List<Plano> ordenarPlanosPorMensalidade() {
        List<Plano> planosOrdenados = new ArrayList<>(planos);

        for (int i = 1; i < planosOrdenados.size(); i++) {
            Plano planoX = planosOrdenados.get(i);
            Integer j = i - 1;

            while (j >= 0 && planosOrdenados.get(j).calcularMensalidade() > planoX.calcularMensalidade()) {
                planosOrdenados.set(j + 1, planosOrdenados.get(j));
                j--;
            }

            planosOrdenados.set(j + 1, planoX);
        }

        return planosOrdenados;
    }

    public List<Agendavel> ordenarAgendaveisPorCapacidade() {
        List<Agendavel> agendaveis =  new ArrayList<>();

        for (Plano plano : planos) {
            if (plano instanceof Agendavel agendavel) {
                agendaveis.add(agendavel);
            }
        }

        agendaveis.addAll(avaliacoes);

        for (int i = 1; i < agendaveis.size(); i++) {
            Agendavel agendavelX = agendaveis.get(i);
            Integer j = i - 1;

            while (j >= 0 && agendaveis.get()) {

            }
        }
    }

    public String getNome() {
        return nome;
    }

    public List<Plano> getPlanos() {
        return planos;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public List<AvaliacaoFisica> getAvaliacoes() {
        return avaliacoes;
    }
}
