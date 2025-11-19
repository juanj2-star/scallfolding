package co.edu.umanizales.soccerteam_api.repository;

import co.edu.umanizales.soccerteam_api.model.Team;
import co.edu.umanizales.soccerteam_api.model.Training;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TrainingRepository {
    private final List<Training> trainings = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Training> findAll() {
        return new ArrayList<>(trainings);
    }

    public Optional<Training> findById(Long id) {
        return trainings.stream()
                .filter(t -> t.getId() != null && t.getId().equals(id))
                .findFirst();
    }

    public Training save(Training training) {
        if (training.getId() == null) {
            training.setId(idCounter.getAndIncrement());
            trainings.add(training);
        } else {
            trainings.removeIf(t -> t.getId() != null && t.getId().equals(training.getId()));
            trainings.add(training);
        }
        return training;
    }

    public void deleteById(Long id) {
        trainings.removeIf(t -> t.getId() != null && t.getId().equals(id));
    }

    public boolean existsByTeamAndSessionDateBetween(Team team, LocalDateTime startTime, LocalDateTime endTime, Long excludeId) {
        return trainings.stream().anyMatch(training -> 
            training.getTeam() != null && training.getTeam().equals(team) &&
            (excludeId == null || !excludeId.equals(training.getId())) &&
            !(training.getSessionDate().plusMinutes(training.getDurationMinutes()).isBefore(startTime) ||
              training.getSessionDate().isAfter(endTime))
        );
    }
    
    public boolean hasOverlappingSession(Team team, LocalDateTime startTime, LocalDateTime endTime, Long excludeId) {
        return existsByTeamAndSessionDateBetween(team, startTime, endTime, excludeId);
    }
}
