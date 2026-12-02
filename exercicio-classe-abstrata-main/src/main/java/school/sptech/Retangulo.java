package school.sptech;

public class Retangulo extends Figura {

    private Double base;
    private Double altura;

    @Override
    public Double calcularArea() {
        return base * altura;
    }

    public Double getBase() {
        return base;
    }

    public void setBase(Double base) {
        this.base = base;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "Retangulo{" +
                "base=" + base +
                ", altura=" + altura +
                "} " + super.toString();
    }
}
