package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Coach;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CoachService {
    private final List<Coach> coaches = new ArrayList<>();
    private long nextId = 1L;

    public List<Coach> getAll() {
        return coaches;
    }

    public Coach getById(long id) {
        for (Coach c : coaches) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Coach add(Coach coach) {
        coach.setId(nextId++);
        coaches.add(coach);
        return coach;
    }

    public Coach update(long id, Coach updated) {
        for (int i = 0; i < coaches.size(); i++) {
            Coach current = coaches.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                coaches.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < coaches.size(); i++) {
            if (coaches.get(i).getId() == id) {
                coaches.remove(i);
                return true;
            }
        }
        return false;
    }
}
