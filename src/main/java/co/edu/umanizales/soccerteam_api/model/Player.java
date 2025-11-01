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
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String nationality;
    private String position;
    private Integer jerseyNumber;
    private Double height;
    private Double weight;
    private String preferredFoot;
    private Long teamId;
}
