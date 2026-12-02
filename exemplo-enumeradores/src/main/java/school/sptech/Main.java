package school.sptech;

import javax.sound.midi.spi.SoundbankReader;

public class Main {

    public static void main(String[] args) {
        Carta carta01 = new Carta(Naipe.COPAS, Simbolo.AS);
        Carta carta02 = new Carta(Naipe.OUROS, Simbolo.K);
        Carta carta03 = new Carta(Naipe.ESPADAS, Simbolo.DEZ);

        System.out.println(carta01);
        System.out.println(carta02);

        // Printar só o unicode do naipe da carta01
        System.out.println("Naipe carta 1: " + carta01.getNaipe().getUnicode());

        // Printar unicode espadas
        System.out.println("Unicode espadas: " + Naipe.ESPADAS.getUnicode());

        // Selecionar um naipe
        Naipe naipeAleatorio = Naipe.ESPADAS;
        System.out.println("Printando o Naipe");
        System.out.println(naipeAleatorio);

        // Pegar o nome da constante -> transforma em string
        String nomeNaipe = Naipe.ESPADAS.name();
        System.out.println("Printando o .name");
        System.out.println(nomeNaipe);

        // toString
        String nomeNaipe2 = Naipe.ESPADAS.toString();
        System.out.println("Printando o toString");
        System.out.println(nomeNaipe2);

        // Comparar um enum
        if (carta01.getNaipe().equals(Naipe.COPAS)) {
            System.out.println("Carta 01 é copas");
        } else {
            System.out.println("Carta 01 não é copas");
        }

        // Comparar usando o compareTo -> UTILIZA A ORDEM QUE CRIOU AS CONSTANTES
        if (carta02.getSimbolo().compareTo(carta03.getSimbolo()) > 0) {
            System.out.println("Carta 2 comparado maior que zero");
        } else if (carta02.getSimbolo().compareTo(carta03.getSimbolo()) == 0) {
            System.out.println("Carta 2 comparado deu zero");
        } else {
            System.out.println("Carta 2 comparado menor que zero");
        }

        // ordinal -> pega a posição da constante no enum
        System.out.println("ORDINAL");
        System.out.println(Simbolo.AS.ordinal());

        // valueOf -> transforma String em enum
        // Lança exception se o valor não existir na constante
        Naipe naipeConvertido = Naipe.valueOf("OUROS");
        System.out.println(naipeConvertido);

        // .values -> converte o enum para uma array
        Simbolo[] todosOsSimbolos = Simbolo.values();
        // todosOsSimbolos.for
        for (Simbolo simbolo : todosOsSimbolos) {
            System.out.println(simbolo);
        }
    }
}
