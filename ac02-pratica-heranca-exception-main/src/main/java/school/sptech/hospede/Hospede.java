package school.sptech.hospede;

import school.sptech.exceptions.DadoInvalidoException;
import school.sptech.exceptions.LimiteReservasExcedidoException;

import java.util.ArrayList;
import java.util.List;

public class Hospede {
    protected String nome;
    protected String cpf;
    protected Integer limiteReservasAtivas;
    protected List<Reserva> reservas;

    public Hospede(String nome, String cpf) {
        if (nome == null || nome.isBlank() || cpf == null || cpf.isBlank()) {
            throw new DadoInvalidoException();
        }

        this.nome = nome;
        this.cpf = cpf;
        this.limiteReservasAtivas = 3;
        this.reservas = new ArrayList<>();
    }

    public Integer contarReservasAtivas() {
        Integer qtd = 0;

        for (Reserva reserva : reservas) {
            if (reserva.getAtiva() == true) {
                qtd++;
            }
        }

        return qtd;
    }

    public void adicionarReserva(Integer numeroQuarto, Integer qtdDiarias, Double valorDiaria) {
        if (contarReservasAtivas().equals(this.limiteReservasAtivas)) {
            throw new LimiteReservasExcedidoException();
        }

        Reserva reserva = new Reserva(numeroQuarto, qtdDiarias, valorDiaria);

        reservas.add(reserva);
    }

    public Double calcularTotalGasto() {
        Double soma = 0.0;

        for (Reserva reserva : reservas) {
            soma += reserva.calcularValor();
        }

        return soma;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Integer getLimiteReservasAtivas() {
        return limiteReservasAtivas;
    }

    public void setLimiteReservasAtivas(Integer limiteReservasAtivas) {
        this.limiteReservasAtivas = limiteReservasAtivas;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
