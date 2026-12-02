package school.sptech;

public class Turista extends Hospede {

    private Boolean guiaTuristico;
    private Boolean altaTemporada;

    public Turista(String nome, String documento, Integer quarto, Integer dias, Double consumo, Boolean guiaTuristico, Boolean altaTemporada) {
        super(nome, documento, quarto, dias, consumo);
        this.guiaTuristico = guiaTuristico;
        this.altaTemporada = altaTemporada;
    }

    @Override
    public Double calcularDiaria() {
        Double diaria = 1500.0;

        if (altaTemporada) {
            diaria = diaria * 1.3;
        }

        if (guiaTuristico) {
            diaria += 500;
        }

        return diaria;
    }

    @Override
    public Integer calcularPontosFidelidade() {
        Integer pontos = 0;

        Double valorGasto = calcularTotalEstadia();

        pontos = (int) (valorGasto / 100);

        return pontos;
    }

    @Override
    public String getTipo() {
        return "Turista";
    }

    public Boolean getGuiaTuristico() {
        return guiaTuristico;
    }

    public void setGuiaTuristico(Boolean guiaTuristico) {
        this.guiaTuristico = guiaTuristico;
    }

    public Boolean getAltaTemporada() {
        return altaTemporada;
    }

    public void setAltaTemporada(Boolean altaTemporada) {
        this.altaTemporada = altaTemporada;
    }
}
