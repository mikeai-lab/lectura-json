package modelos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Planetas {

    @JsonProperty("name")
    private String name;
    @JsonProperty("rotation_period")
    private int rotation_period;
    @JsonProperty("orbital_period")
    private int orbital_period;
    @JsonProperty("diameter")
    private int diameter;
    @JsonProperty("climate")
    private String climate;
    @JsonProperty("gravity")
    private String gravity;
    @JsonProperty("terrain")
    private String terrain;
    @JsonProperty("surface_water")
    private int surface_water;
    @JsonProperty("population")
    private double population;

    public String getName() {
        return name;
    }

    public double getPopulation() {
        return population;
    }

    @Override
    public String toString() {
        final var multilinea = """
                {
                     name: %s
                     rotation_period: %d
                     orbital_period: %d
                     diameter: %d
                     climate: %s
                     gravity: %s
                     terrain: %s
                     surface_water: %d
                     population: %.0f
                
                }
                """;

        return String.format(multilinea, name, rotation_period, orbital_period, diameter, climate, gravity, terrain, surface_water, population);
    }
}
