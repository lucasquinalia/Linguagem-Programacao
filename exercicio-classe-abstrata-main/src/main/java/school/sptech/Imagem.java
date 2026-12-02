package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Imagem {

    private List<Figura> figuras = new ArrayList<>();

    public void adicionar(Figura figura) {
        if (figura == null) {
            return;
        }

        figuras.add(figura);
    }

    public Double calcularSomaDasAreas() {
        Double soma = 0.0;

        for (Figura figura : figuras) {
            soma += figura.calcularArea();
        }

        return soma;
    }

    public List<Figura> buscarPorAreaMaiorQue20() {
        List<Figura> maioresQue20 = new ArrayList<>();

        for (Figura figura : figuras) {
            if (figura.calcularArea() > 20) {
                maioresQue20.add(figura);
            }
        }

        return maioresQue20;
    }

    public List<Figura> buscarQuadrados() {
        List<Figura> quadrados = new ArrayList<>();

        for (Figura figura : figuras) {
            if (figura instanceof Quadrado) {
                quadrados.add(figura);
            }
        }

        return quadrados;
    }
}
