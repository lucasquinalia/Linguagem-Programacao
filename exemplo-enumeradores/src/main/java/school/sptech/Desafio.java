package school.sptech;

public class Desafio {

    public static void main(String[] args) {

        String naipe1 = "oUrOs";
        Integer simbolo1 = 8;

        Carta carta1 = new Carta(Naipe.valueOf(naipe1.toUpperCase()), Simbolo.atribuirSimbolo(simbolo1));
        System.out.println(carta1);

        String naipe2 = "espadas";
        Integer simbolo2 = 9;

        Carta carta2 = new Carta(Naipe.valueOf(naipe2.toUpperCase()), Simbolo.atribuirSimbolo(simbolo2));
        System.out.println(carta2);
    }
}
