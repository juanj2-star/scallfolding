package co.edu.umanizales.soccerteam_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Coach {
    private long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String nationality;
    private String licenseType;
    private int yearsOfExperience;
    private Team team;
    private LocalDate hireDate;
}
