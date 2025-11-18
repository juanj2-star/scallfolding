package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Stadium;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StadiumService {
    private final List<Stadium> stadiums = new ArrayList<>();
    private long nextId = 1L;

    public List<Stadium> getAll() {
        return stadiums;
    }

    public Stadium getById(long id) {
        for (Stadium s : stadiums) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public Stadium add(Stadium stadium) {
        stadium.setId(nextId++);
        stadiums.add(stadium);
        return stadium;
    }

    public Stadium update(long id, Stadium updated) {
        for (int i = 0; i < stadiums.size(); i++) {
            Stadium current = stadiums.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                stadiums.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < stadiums.size(); i++) {
            if (stadiums.get(i).getId() == id) {
                stadiums.remove(i);
                return true;
            }
        }
        return false;
    }
}
