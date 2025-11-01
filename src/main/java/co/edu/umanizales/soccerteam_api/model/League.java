package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Represents a soccer league.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class League {
    private Long id;
    private String name;
    private String country;
    private String division;
    private Integer numberOfTeams;
    private String season;
    private List<Long> teamIds;
}
