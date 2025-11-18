package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Player;
import co.edu.umanizales.soccerteam_api.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public List<Player> getAll() {
        return playerService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Player> getById(@PathVariable long id) {
        Player player = playerService.getById(id);
        if (player == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(player);
    }

    @PostMapping
    public ResponseEntity<Player> add(@RequestBody Player player) {
        return ResponseEntity.ok(playerService.add(player));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Player> update(@PathVariable long id, @RequestBody Player player) {
        Player updated = playerService.update(id, player);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = playerService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
