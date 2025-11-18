package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Position;
import co.edu.umanizales.soccerteam_api.service.PositionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/positions")
public class PositionController {

    private final PositionService positionService;

    public PositionController(PositionService positionService) {
        this.positionService = positionService;
    }

    @GetMapping
    public List<Position> getAll() {
        return positionService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Position> getById(@PathVariable long id) {
        Position position = positionService.getById(id);
        if (position == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(position);
    }

    @PostMapping
    public ResponseEntity<Position> add(@RequestBody Position position) {
        return ResponseEntity.ok(positionService.add(position));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Position> update(@PathVariable long id, @RequestBody Position position) {
        Position updated = positionService.update(id, position);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = positionService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
