package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Represents a soccer stadium.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stadium {
    private long id;
    private String name;
    private String city;
    private String country;
    private int capacity;
    private int yearBuilt;
    private String surfaceType;
    private boolean hasRoof;
    private List<Team> teams;
}
