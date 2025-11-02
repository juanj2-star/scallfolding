package co.edu.umanizales.soccerteam_api.model;

public enum Country {
    COLOMBIA("Colombia"),
    ARGENTINA("Argentina"),
    BRASIL("Brasil"),
    CHILE("Chile"),
    ECUADOR("Ecuador"),
    PERU("Perú"),
    URUGUAY("Uruguay"),
    PARAGUAY("Paraguay"),
    BOLIVIA("Bolivia"),
    VENEZUELA("Venezuela"),
    MEXICO("México"),
    ESPANA("España"),
    ESTADOS_UNIDOS("Estados Unidos"),
    CANADA("Canadá"),
    ALEMANIA("Alemania"),
    FRANCIA("Francia"),
    ITALIA("Italia"),
    PORTUGAL("Portugal"),
    REINO_UNIDO("Reino Unido");

    private final String name;

    Country(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
