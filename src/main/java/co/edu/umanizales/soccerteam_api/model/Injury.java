package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Represents a player injury.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Injury {
    private long id;
    private Player player;
    private String injuryType;
    private String bodyPart;
    private String severity;
    private LocalDate injuryDate;
    private LocalDate expectedRecoveryDate;
    private LocalDate actualRecoveryDate;
    private String status;
    private String treatment;
}
