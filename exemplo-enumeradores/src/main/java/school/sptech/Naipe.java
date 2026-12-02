package school.sptech;

// Enum -> enumerador
// Lista de valores constantes
// Padrão de nomenclatura: SCREAMING_CASE
public enum Naipe {

    OUROS("♦️"),
    PAUS("♣️"),
    ESPADAS("♠️"),
    COPAS("♥️");

    private final String unicode;

    // Não posso ter construtor público
    // Se tivesse, outra classe poderia criar um Naipe
    // Por padrão, o construtor do ENUM é privado
    Naipe(String unicode) {
        this.unicode = unicode;
    }

    public String getUnicode() {
        return unicode;
    }

    @Override
    public String toString() {
        return "Naipe{" +
                "unicode='" + unicode + '\'' +
                "} " + super.toString();
    }
}
