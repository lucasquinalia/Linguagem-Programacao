package school.sptech;

import school.sptech.exceptions.HospedeForaDoHotelException;
import school.sptech.exceptions.QuartoInvalidoException;
import school.sptech.exceptions.QuartoOcupadoException;
import school.sptech.exceptions.ValorInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String nome;
    private List<Hospede> hospedes;

    public Hotel(String nome) {
        this.nome = nome;
        this.hospedes = new ArrayList<>();
    }

    public void checkIn(Hospede hospede, Integer quarto) throws QuartoOcupadoException {
        if (hospede == null) {
            throw new ValorInvalidoException("O hóspede não pode ser nulo");
        }

        if (quarto == null || quarto <= 0) {
            throw new QuartoInvalidoException("O número do quarto não pode ser nulo e nem menor/igual do que zero");
        }

        for (Hospede hospedeAtual : hospedes) {
            if (hospedeAtual == hospede) {
                return;
            }

            if (hospedeAtual.getQuarto() == quarto) {
                throw new QuartoOcupadoException("O quarto informado está ocupado");
            }
        }

        hospede.setQuarto(quarto);
        hospedes.add(hospede);
    }

    public Double checkOut(Hospede hospede) {
        if (hospede == null) {
            throw new HospedeForaDoHotelException("Hóspede não está no hotel");
        }

        Boolean hospedeNoHotel = false;

        for (int i = 0; i < hospedes.size(); i++) {
            if (hospedes.get(i) == hospede) {
                hospedeNoHotel = true;
                hospedes.get(i).setQuarto(null);
                hospedes.remove(i);
            }
        }

        if (!hospedeNoHotel) {
            throw new HospedeForaDoHotelException("Hóspede não está no hotel");
        }

        return hospede.calcularTotalEstadia();
    }

    public Boolean verificarDisponibilidadeDoQuarto(Integer quarto) {
        if (quarto == null || quarto <= 0) {
            throw new QuartoInvalidoException("O número do quarto não pode ser nulo e nem menor/igual do que zero");
        }

        Boolean quartoLivre = true;

        for (Hospede hospede : hospedes) {
            if (hospede.getQuarto().equals(quarto)) {
                quartoLivre = false;
            }
        }

        return quartoLivre;
    }

    public Boolean transferirQuarto(Hospede hospede, Integer novoQuarto) {
        if (hospede == null) {
            throw new HospedeForaDoHotelException("Hóspede não está no hotel");
        }

        Boolean hospedeNoHotel = false;

        for (Hospede hospedeAtual : hospedes) {
            if (hospedeAtual == hospede) {
                hospedeNoHotel = true;
            }
        }

        if (!hospedeNoHotel) {
            throw new HospedeForaDoHotelException("Hóspede não está no hotel");
        }

        Boolean novoQuartoDisponivel = verificarDisponibilidadeDoQuarto(novoQuarto);

        if (novoQuarto.equals(hospede.getQuarto())) {
            return false;
        }

        if (!novoQuartoDisponivel) {
            return false;
        }

        hospede.setQuarto(novoQuarto);

        return true;
    }

    public Boolean trocarQuartos(Hospede hospedeA, Hospede hospedeB) {
        if (hospedeA == null || hospedeB == null) {
            throw new HospedeForaDoHotelException("Hóspede não está no hotel");
        }

        Boolean hospedeANoHotel = false;
        Boolean hospedeBNoHotel = false;

        for (Hospede hospedeAtual : hospedes) {
            if (hospedeAtual == hospedeA) {
                hospedeANoHotel = true;
            }

            if (hospedeAtual == hospedeB) {
                hospedeBNoHotel = true;
            }
        }

        if (!hospedeANoHotel || !hospedeBNoHotel) {
            throw new HospedeForaDoHotelException("Hóspede não está no hotel");
        }

        if (hospedeA == hospedeB) {
            return false;
        }

        Integer quartoA = hospedeA.getQuarto();
        hospedeA.setQuarto(hospedeB.getQuarto());
        hospedeB.setQuarto(quartoA);

        return true;
    }

    public Integer buscarProximoQuartoLivre(Integer inicio, Integer fim) {
        if (inicio == null || fim == null || inicio <= 0) {
            throw new QuartoInvalidoException("O número do quarto não pode ser nulo e nem menor/igual do que zero");
        }

        if (inicio > fim) {
            throw new ValorInvalidoException("O valor de início deve ser antes do fim");
        }

        for (int i = inicio; i <= fim; i++) {
            if (verificarDisponibilidadeDoQuarto(i)) {
                return i;
            }
        }

        return null;
    }

    public Hospede buscarHospedeComMaisPontos() {
        if (hospedes.isEmpty()) {
            return null;
        }

        Integer indiceMaior = 0;

        for (int i = 1; i < hospedes.size(); i++) {
            if (hospedes.get(i).calcularPontosFidelidade() > hospedes.get(indiceMaior).calcularPontosFidelidade()) {
                indiceMaior = i;
            }
        }

        Integer maiorQuantidadePontos = hospedes.get(indiceMaior).calcularPontosFidelidade();

        List<Hospede> hospedesComMaisPontos = new ArrayList<>();

        for (Hospede hospede : hospedes) {
            if (hospede.calcularPontosFidelidade().equals(maiorQuantidadePontos)) {
                hospedesComMaisPontos.add(hospede);
            }
        }

        Integer indiceMaiorEstadia = 0;

        for (int i = 1; i < hospedesComMaisPontos.size(); i++) {
            if (hospedesComMaisPontos.get(i).calcularTotalEstadia() > hospedesComMaisPontos.get(indiceMaiorEstadia).calcularTotalEstadia()) {
                indiceMaiorEstadia = i;
            }
        }

        return hospedesComMaisPontos.get(indiceMaiorEstadia);
    }

    public List<Turista> getTuristas() {
        List<Turista> turistas = new ArrayList<>();

        for (Hospede hospede : hospedes) {
            if (hospede instanceof Turista) {
                turistas.add((Turista) hospede);
            }
        }

        return turistas;
    }

    public Integer aplicarCortesias() {
        Integer quantidade = 0;

        if (hospedes.isEmpty()) {
            return 0;
        }

        for (Hospede hospede : hospedes) {
            if (hospede instanceof Turista) {
                if (((Turista) hospede).getAltaTemporada() && !(((Turista) hospede).getGuiaTuristico())) {
                    ((Turista) hospede).setGuiaTuristico(true);
                    quantidade++;
                }
            } else if (hospede instanceof Executivo) {
                if (((Executivo) hospede).getEmpresaConveniada() && !(((Executivo) hospede).getInternet())) {
                    ((Executivo) hospede).setInternet(true);
                    quantidade++;
                }
            }
        }

        return quantidade;
    }

    public String getNome() {
        return nome;
    }

    public List<Hospede> getHospedes() {
        return hospedes;
    }
}
