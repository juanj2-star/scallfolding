package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a soccer stadium.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stadium {
    private Long id;
    private String name;
    private String city;
    private String country;
    private Integer capacity;
    private Integer yearBuilt;
    private String surfaceType;
    private Boolean hasRoof;
    private Long homeTeamId;
}
