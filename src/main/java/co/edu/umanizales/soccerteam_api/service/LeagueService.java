package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.League;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LeagueService {
    private final List<League> leagues = new ArrayList<>();
    private long nextId = 1L;

    public List<League> getAll() {
        return leagues;
    }

    public League getById(long id) {
        for (League l : leagues) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public League add(League league) {
        league.setId(nextId++);
        leagues.add(league);
        return league;
    }

    public League update(long id, League updated) {
        for (int i = 0; i < leagues.size(); i++) {
            League current = leagues.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                leagues.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < leagues.size(); i++) {
            if (leagues.get(i).getId() == id) {
                leagues.remove(i);
                return true;
            }
        }
        return false;
    }
}
