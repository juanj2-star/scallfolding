package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Represents a soccer player.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {
    private long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String nationality;
    private Position position;
    private int jerseyNumber;
    private double height;
    private double weight;
    private String preferredFoot;
    private Team team;
}
