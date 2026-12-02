package school.sptech;

public class VendedorComissao {
    private Integer codigo;
    private String nome;
    private Double vendas;
    private Double taxa;

    public Double calcularSalario() {
        if (vendas == null || taxa == null) {
            return 0.0;
        }

        return vendas * taxa;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getVendas() {
        return vendas;
    }

    public void setVendas(Double vendas) {
        this.vendas = vendas;
    }

    public Double getTaxa() {
        return taxa;
    }

    public void setTaxa(Double taxa) {
        this.taxa = taxa;
    }
}
