package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Coach;
import co.edu.umanizales.soccerteam_api.service.CoachService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coaches")
public class CoachController {

    private final CoachService coachService;

    public CoachController(CoachService coachService) {
        this.coachService = coachService;
    }

    @GetMapping
    public List<Coach> getAll() {
        return coachService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coach> getById(@PathVariable long id) {
        Coach coach = coachService.getById(id);
        if (coach == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(coach);
    }

    @PostMapping
    public ResponseEntity<Coach> add(@RequestBody Coach coach) {
        return ResponseEntity.ok(coachService.add(coach));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coach> update(@PathVariable long id, @RequestBody Coach coach) {
        Coach updated = coachService.update(id, coach);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = coachService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
