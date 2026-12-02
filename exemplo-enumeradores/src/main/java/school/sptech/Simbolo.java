package school.sptech;

public enum Simbolo {
    AS(1),
    DOIS(2),
    TRES(3),
    QUATRO(4),
    CINCO(5),
    SEIS(6),
    SETE(7),
    NOVE(9),
    OITO(8),
    DEZ(10),
    J(11),
    Q(12),
    K(13),
    CORINGA(14);

    private final Integer valor;

    Simbolo(Integer valor) {
        this.valor = valor;
    }

    public static Simbolo atribuirSimbolo(Integer numero) {
        Simbolo[] simbolos = Simbolo.values();

        for (Simbolo simbolo : simbolos) {
            if (simbolo.getValor().equals(numero)) {
                return simbolo;
            }
        }

        return null;
    }

    public Integer getValor() {
        return valor;
    }
}
