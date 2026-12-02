package school.sptech;

import school.sptech.exceptions.DadoInvalidoException;
import school.sptech.exceptions.HospedeNaoEncontradoException;
import school.sptech.exceptions.QuartoIndisponivelException;
import school.sptech.hospede.Hospede;
import school.sptech.hospede.HospedeVip;
import school.sptech.hospede.Reserva;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String nome;
    private List<Hospede> hospedes;

    public Hotel(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new DadoInvalidoException();
        }

        this.nome = nome;
        this.hospedes = new ArrayList<>();
    }

    public Hospede buscarPorCpf(String cpf) {
        for (Hospede hospede : hospedes) {
            if (hospede.getCpf().equals(cpf)) {
                return hospede;
            }
        }

        throw new HospedeNaoEncontradoException();
    }

    public Double calcularFaturamentoTotal() {
        Double soma = 0.0;

        for (Hospede hospede : hospedes) {
            soma += hospede.calcularTotalGasto();
        }

        return soma;
    }

    public Hospede buscarHospedeQueMaisGastou() {
        if (hospedes.isEmpty()) {
            return null;
        }

        Integer indice = 0;

        for (int i = 0; i < hospedes.size(); i++) {
            if (hospedes.get(i).calcularTotalGasto() > hospedes.get(indice).calcularTotalGasto()) {
                indice = i;
            }
        }

        return hospedes.get(indice);
    }

    public List<HospedeVip> buscarHospedesVip() {
        List<HospedeVip> hospedesVip = new ArrayList<>();

        for (Hospede hospede : hospedes) {
            if (hospede instanceof HospedeVip) {
                hospedesVip.add((HospedeVip) hospede);
            }
        }

        return hospedesVip;
    }

    public void cadastrarHospede(Hospede hospede) {
        for (Hospede hospedeAtual : hospedes) {
            if (hospedeAtual.getCpf().equals(hospede.getCpf())) {
                return;
            }
        }

        hospedes.add(hospede);
    }

    public List<Hospede> buscarPorTipo(String tipo) {
        List<Hospede> hospedesFiltrados = new ArrayList<>();

        for (Hospede hospede : hospedes) {
            if (hospede instanceof HospedeVip && tipo.equalsIgnoreCase("vip")) {
                hospedesFiltrados.add(hospede);
            } else if (!(hospede instanceof HospedeVip) && tipo.equalsIgnoreCase("classico")) {
                hospedesFiltrados.add(hospede);
            }
        }

        return hospedesFiltrados;
    }

    public void verificarDisponibilidade(Integer numeroQuarto) throws QuartoIndisponivelException {
        if (numeroQuarto == null || numeroQuarto <= 0) {
            throw new DadoInvalidoException();
        }

        for (Hospede hospede : hospedes) {
            for (Reserva reserva : hospede.getReservas()) {
                if (reserva.getNumeroQuarto().equals(numeroQuarto) && reserva.getAtiva()) {
                    throw new QuartoIndisponivelException();
                }
            }
        }
    }

    public void reservar(String cpf, Integer numeroQuarto, Integer qtdDiarias, Double valorDiaria) {
        Hospede hospede = buscarPorCpf(cpf);

        try {
            verificarDisponibilidade(numeroQuarto);
        } catch (QuartoIndisponivelException e) {
            System.out.println("O quarto desejado está indisponível.");
            return;
        }

        hospede.adicionarReserva(numeroQuarto, qtdDiarias, valorDiaria);
    }

    public void promoverParaVip(String cpf, Double percentualDesconto) {
        if (percentualDesconto == null || percentualDesconto < 0 || percentualDesconto > 50) {
            throw new DadoInvalidoException();
        }

        Hospede hospede = buscarPorCpf(cpf);

        Double media = 0.0;

        List<Hospede> hospedesClassicos = buscarPorTipo("classico");

        for (Hospede hospedeClassico : hospedesClassicos) {
            media += hospedeClassico.calcularTotalGasto();
        }

        media /= hospedesClassicos.size();

        if (hospede instanceof HospedeVip ||
                hospede.getReservas().size() < 3 ||
                hospede.calcularTotalGasto() <= media * 0.7) {
            return;
        }

        for (int i = 0; i < hospedes.size(); i++) {
            if (hospedes.get(i).getCpf().equals(hospede.getCpf())) {
                hospedes.remove(i);
            }
        }

        HospedeVip hospedePromovido = new HospedeVip(hospede.getNome(), hospede.getCpf(), percentualDesconto);

        for (Reserva reserva : hospede.getReservas()) {
            hospedePromovido.adicionarReserva(reserva.getNumeroQuarto(), reserva.getQtdDiarias(), reserva.getValorDiaria());

            if (!reserva.getAtiva()) {
                for (Reserva hospedePromovidoReserva : hospedePromovido.getReservas()) {
                    if (hospedePromovidoReserva.getNumeroQuarto().equals(reserva.getNumeroQuarto()) &&
                            hospedePromovidoReserva.getValorDiaria().equals(reserva.getValorDiaria()) &&
                            hospedePromovidoReserva.getQtdDiarias().equals(reserva.getQtdDiarias())) {
                        hospedePromovidoReserva.finalizar();
                    }
                }
            }
        }

        hospedes.add(hospedePromovido);
    }

    public String getNome() {
        return nome;
    }

    public List<Hospede> getHospedes() {
        return hospedes;
    }
}
