package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.League;
import co.edu.umanizales.soccerteam_api.service.LeagueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leagues")
public class LeagueController {

    private final LeagueService leagueService;

    public LeagueController(LeagueService leagueService) {
        this.leagueService = leagueService;
    }

    @GetMapping
    public List<League> getAll() {
        return leagueService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<League> getById(@PathVariable long id) {
        League league = leagueService.getById(id);
        if (league == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(league);
    }

    @PostMapping
    public ResponseEntity<League> add(@RequestBody League league) {
        return ResponseEntity.ok(leagueService.add(league));
    }

    @PutMapping("/{id}")
    public ResponseEntity<League> update(@PathVariable long id, @RequestBody League league) {
        League updated = leagueService.update(id, league);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = leagueService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
