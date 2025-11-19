package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Represents a training session.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Training {
    private Long id;

    private Team team;

    private LocalDateTime sessionDate;

    private int durationMinutes;

    private String location;

    private String trainingType;

    private String focus;

    private List<Player> players;

    private Coach coach;

    private String notes;
}
