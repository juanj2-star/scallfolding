package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents a player contract.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contract {
    private long id;
    private Player player;
    private Team team;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal salary;
    private String contractType;
    private BigDecimal releaseClause;
    private boolean isActive;
}
