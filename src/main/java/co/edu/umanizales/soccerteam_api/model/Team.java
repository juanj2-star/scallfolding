package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents a soccer team.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Team {
    private long id;
    private String name;
    private String city;
    private String country;
    private LocalDate foundedDate;
    private Stadium stadium;
    private String colors;
    private Coach coach;
    private List<Player> players;
}
