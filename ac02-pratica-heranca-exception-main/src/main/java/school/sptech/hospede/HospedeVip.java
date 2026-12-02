package school.sptech.hospede;

import school.sptech.exceptions.DadoInvalidoException;

public class HospedeVip extends Hospede {
    private Double percentualDesconto;

    public HospedeVip(String nome, String cpf, Double percentualDesconto) {
        super(nome, cpf);

        if (percentualDesconto == null ||
                percentualDesconto < 0 ||
                percentualDesconto > 50) {
            throw new DadoInvalidoException();
        }

        this.limiteReservasAtivas = 10;
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public Double calcularTotalGasto() {
        Double soma = 0.0;

        for (Reserva reserva : reservas) {
            soma += reserva.calcularValor() * ( 1 - percentualDesconto / 100);
        }

        return soma;
    }

    public Double getPercentualDesconto() {
        return percentualDesconto;
    }
}
