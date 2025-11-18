package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Position;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PositionService {
    private final List<Position> positions = new ArrayList<>();
    private long nextId = 1L;

    public List<Position> getAll() {
        return positions;
    }

    public Position getById(long id) {
        for (Position p : positions) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public Position add(Position position) {
        position.setId(nextId++);
        positions.add(position);
        return position;
    }

    public Position update(long id, Position updated) {
        for (int i = 0; i < positions.size(); i++) {
            Position current = positions.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                positions.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < positions.size(); i++) {
            if (positions.get(i).getId() == id) {
                positions.remove(i);
                return true;
            }
        }
        return false;
    }
}
