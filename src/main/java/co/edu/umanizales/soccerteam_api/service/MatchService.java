package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Match;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MatchService {
    private final List<Match> matches = new ArrayList<>();
    private long nextId = 1L;

    public List<Match> getAll() {
        return matches;
    }

    public Match getById(long id) {
        for (Match m : matches) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public Match add(Match match) {
        match.setId(nextId++);
        matches.add(match);
        return match;
    }

    public Match update(long id, Match updated) {
        for (int i = 0; i < matches.size(); i++) {
            Match current = matches.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                matches.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < matches.size(); i++) {
            if (matches.get(i).getId() == id) {
                matches.remove(i);
                return true;
            }
        }
        return false;
    }
}
