package co.edu.umanizales.soccerteam_api.model;

public enum Country {
    COLOMBIA("Colombia");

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
