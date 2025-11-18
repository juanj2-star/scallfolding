package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Team;
import co.edu.umanizales.soccerteam_api.service.TeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public List<Team> getAll() {
        return teamService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Team> getById(@PathVariable long id) {
        Team team = teamService.getById(id);
        if (team == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(team);
    }

    @PostMapping
    public ResponseEntity<Team> add(@RequestBody Team team) {
        return ResponseEntity.ok(teamService.add(team));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Team> update(@PathVariable long id, @RequestBody Team team) {
        Team updated = teamService.update(id, team);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = teamService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
