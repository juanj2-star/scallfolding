package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Represents a soccer match.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Match {
    private Long id;
    private Long homeTeamId;
    private Long awayTeamId;
    private LocalDateTime matchDate;
    private String stadium;
    private Integer homeScore;
    private Integer awayScore;
    private String status;
    private String referee;
    private Integer attendance;
}
