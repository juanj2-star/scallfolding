package co.edu.umanizales.soccerteam_api.model;

public enum City {
    // Colombia
    BOGOTA("Bogotá", Country.COLOMBIA),
    MEDELLIN("Medellín", Country.COLOMBIA),
    CALI("Cali", Country.COLOMBIA),
    BARRANQUILLA("Barranquilla", Country.COLOMBIA),
    
    // Argentina
    BUENOS_AIRES("Buenos Aires", Country.ARGENTINA),
    CORDOBA("Córdoba", Country.ARGENTINA),
    ROSARIO("Rosario", Country.ARGENTINA),
    
    // Brasil
    SAO_PAULO("São Paulo", Country.BRASIL),
    RIO_DE_JANEIRO("Río de Janeiro", Country.BRASIL),
    BRASILIA("Brasilia", Country.BRASIL),
    
    // Chile
    SANTIAGO("Santiago", Country.CHILE),
    VALPARAISO("Valparaíso", Country.CHILE),
    
    // México
    CIUDAD_DE_MEXICO("Ciudad de México", Country.MEXICO),
    GUADALAJARA("Guadalajara", Country.MEXICO),
    
    // España
    MADRID("Madrid", Country.ESPANA),
    BARCELONA("Barcelona", Country.ESPANA),
    
    // Estados Unidos
    NUEVA_YORK("Nueva York", Country.ESTADOS_UNIDOS),
    LOS_ANGELES("Los Ángeles", Country.ESTADOS_UNIDOS),
    
    // Otros países
    LIMA("Lima", Country.PERU),
    QUITO("Quito", Country.ECUADOR),
    MONTEVIDEO("Montevideo", Country.URUGUAY),
    ASUNCION("Asunción", Country.PARAGUAY),
    LA_PAZ("La Paz", Country.BOLIVIA),
    CARACAS("Caracas", Country.VENEZUELA),
    TORONTO("Toronto", Country.CANADA),
    BERLIN("Berlín", Country.ALEMANIA),
    PARIS("París", Country.FRANCIA),
    ROMA("Roma", Country.ITALIA),
    LISBOA("Lisboa", Country.PORTUGAL),
    LONDRES("Londres", Country.REINO_UNIDO);

    private final String name;
    private final Country country;

    City(String name, Country country) {
        this.name = name;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public Country getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return name + ", " + country.getName();
    }
}
