package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a player position on the field.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    private long id;
    private String name;
    private String abbreviation;
    private String category;
    private String description;
}
