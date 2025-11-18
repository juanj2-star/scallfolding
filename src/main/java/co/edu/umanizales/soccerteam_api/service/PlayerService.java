package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Player;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlayerService {
    private final List<Player> players = new ArrayList<>();
    private long nextId = 1L;

    public List<Player> getAll() {
        return players;
    }

    public Player getById(long id) {
        for (Player p : players) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public Player add(Player player) {
        player.setId(nextId++);
        players.add(player);
        return player;
    }

    public Player update(long id, Player updated) {
        for (int i = 0; i < players.size(); i++) {
            Player current = players.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                players.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getId() == id) {
                players.remove(i);
                return true;
            }
        }
        return false;
    }
}
