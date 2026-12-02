package school.sptech;

public class Servico implements Validavel {
    private String descricao;
    private Double valor;

    public Servico(String descricao, Double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    @Override
    public Double calcularTributo() {
        return valor * 0.25;
    }

    @Override
    public void validar() {
        if (descricao == null || descricao.isBlank() || valor == null) {
            throw new IllegalStateException("Serviço inválido");
        }
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
