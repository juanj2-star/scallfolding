package co.edu.umanizales.soccerteam_api.model;

public enum City {
    // Ciudades con equipos de la Primera A de Colombia (Liga BetPlay Dimayor 2024)
    BOGOTA("Bogotá", Country.COLOMBIA),                    // Millonarios, Santa Fe, La Equidad
    MEDELLIN("Medellín", Country.COLOMBIA),                // Atlético Nacional, Independiente Medellín
    CALI("Cali", Country.COLOMBIA),                        // América de Cali, Deportivo Cali
    BARRANQUILLA("Barranquilla", Country.COLOMBIA),        // Junior, Atlético Junior
    BUCARAMANGA("Bucaramanga", Country.COLOMBIA),         // Atlético Bucaramanga
    PEREIRA("Pereira", Country.COLOMBIA),                  // Deportivo Pereira
    MANIZALES("Manizales", Country.COLOMBIA),              // Once Caldas
    TUNJA("Tunja", Country.COLOMBIA),                     // Patriotas Boyacá
    PASTO("Pasto", Country.COLOMBIA),                     // Deportivo Pasto
    CUCUTA("Cúcuta", Country.COLOMBIA),                   // Cúcuta Deportivo
    ARMENIA("Armenia", Country.COLOMBIA),                 // Deportes Quindío
    IBAGUE("Ibagué", Country.COLOMBIA),                   // Deportes Tolima
    NEIVA("Neiva", Country.COLOMBIA),                     // Atlético Huila
    VILLAVICENCIO("Villavicencio", Country.COLOMBIA),     // Llaneros FC
    CARTAGENA("Cartagena", Country.COLOMBIA),             // Real Cartagena
    MONTERIA("Montería", Country.COLOMBIA),               // Jaguares de Córdoba
    POPAYAN("Popayán", Country.COLOMBIA),                 // Universitario Popayán
    SOACHA("Soacha", Country.COLOMBIA),                   // Fortaleza CEIF
    BOGOTA_DC("Bogotá D.C.", Country.COLOMBIA),           // Otros equipos de Bogotá
    BARRANCABERMEJA("Barrancabermeja", Country.COLOMBIA), // Alianza Petrolera
    PALMIRA("Palmira", Country.COLOMBIA);                 // Cortuluá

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
