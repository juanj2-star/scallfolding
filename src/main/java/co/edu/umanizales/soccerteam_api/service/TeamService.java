package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Team;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeamService {
    private final List<Team> teams = new ArrayList<>();
    private long nextId = 1L;

    public List<Team> getAll() {
        return teams;
    }

    public Team getById(long id) {
        for (Team t : teams) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public Team add(Team team) {
        team.setId(nextId++);
        teams.add(team);
        return team;
    }

    public Team update(long id, Team updated) {
        for (int i = 0; i < teams.size(); i++) {
            Team current = teams.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                teams.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < teams.size(); i++) {
            if (teams.get(i).getId() == id) {
                teams.remove(i);
                return true;
            }
        }
        return false;
    }
}
