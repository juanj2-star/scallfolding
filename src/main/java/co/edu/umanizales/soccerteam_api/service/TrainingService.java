package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Training;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrainingService {
    private final List<Training> trainings = new ArrayList<>();
    private long nextId = 1L;

    public List<Training> getAll() {
        return trainings;
    }

    public Training getById(Long id) {
        for (Training t : trainings) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    public Training add(Training training) {
        training.setId(nextId++);
        trainings.add(training);
        return training;
    }

    public Training update(Long id, Training updated) {
        for (int i = 0; i < trainings.size(); i++) {
            Training current = trainings.get(i);
            if (current.getId().equals(id)) {
                updated.setId(id);
                trainings.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(Long id) {
        for (int i = 0; i < trainings.size(); i++) {
            if (trainings.get(i).getId().equals(id)) {
                trainings.remove(i);
                return true;
            }
        }
        return false;
    }
}
