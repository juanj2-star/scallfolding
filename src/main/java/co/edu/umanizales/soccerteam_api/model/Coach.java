package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Represents a soccer coach.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Coach {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String nationality;
    private String licenseType;
    private Integer yearsOfExperience;
    private Long teamId;
    private LocalDate hireDate;
}
