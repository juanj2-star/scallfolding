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
    private Long id;
    private String name;
    private String city;
    private String country;
    private LocalDate foundedDate;
    private String stadium;
    private String colors;
    private String coach;
    private List<String> players;
}
