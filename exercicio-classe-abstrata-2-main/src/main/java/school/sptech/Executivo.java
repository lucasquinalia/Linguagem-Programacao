package school.sptech;

public class Executivo extends Hospede {

    private Boolean vip;
    private Boolean internet;
    private Boolean empresaConveniada;

    public Executivo(String nome, String documento, Integer quarto, Integer dias, Double consumo, Boolean vip, Boolean internet, Boolean empresaConveniada) {
        super(nome, documento, quarto, dias, consumo);
        this.vip = vip;
        this.internet = internet;
        this.empresaConveniada = empresaConveniada;
    }

    @Override
    public Double calcularDiaria() {
        Double diaria = 2000.0;

        if (vip) {
            diaria += 1000;
        }

        if (vip && internet) {
            diaria += 250;
        } else if (internet) {
            diaria += 500;
        }

        if (empresaConveniada) {
            diaria = diaria * 0.9;
        }

        return diaria;
    }

    @Override
    public Integer calcularPontosFidelidade() {
        Integer pontos = 0;

        Double valorGasto = calcularTotalEstadia();

        if (vip) {
            pontos = (int) (valorGasto / 100) * 4;
        } else {
            pontos = (int) (valorGasto / 100) * 2;
        }

        return pontos;
    }

    @Override
    public String getTipo() {
        return "Executivo";
    }

    public Boolean getVip() {
        return vip;
    }

    public void setVip(Boolean vip) {
        this.vip = vip;
    }

    public Boolean getInternet() {
        return internet;
    }

    public void setInternet(Boolean internet) {
        this.internet = internet;
    }

    public Boolean getEmpresaConveniada() {
        return empresaConveniada;
    }

    public void setEmpresaConveniada(Boolean empresaConveniada) {
        this.empresaConveniada = empresaConveniada;
    }
}
