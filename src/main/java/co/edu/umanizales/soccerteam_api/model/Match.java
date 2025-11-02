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
    private long id;
    private Team homeTeam;
    private Team awayTeam;
    private LocalDateTime matchDate;
    private Stadium stadium;
    private int homeScore;
    private int awayScore;
    private String status;
    private String referee;
    private int attendance;
}
