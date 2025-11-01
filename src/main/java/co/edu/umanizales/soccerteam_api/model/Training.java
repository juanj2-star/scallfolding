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
    private Long teamId;
    private LocalDateTime sessionDate;
    private Integer durationMinutes;
    private String location;
    private String trainingType;
    private String focus;
    private List<Long> playerIds;
    private Long coachId;
    private String notes;
}
