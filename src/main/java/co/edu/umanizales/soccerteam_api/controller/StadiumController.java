package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Stadium;
import co.edu.umanizales.soccerteam_api.service.StadiumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stadiums")
public class StadiumController {

    private final StadiumService stadiumService;

    public StadiumController(StadiumService stadiumService) {
        this.stadiumService = stadiumService;
    }

    @GetMapping
    public List<Stadium> getAll() {
        return stadiumService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stadium> getById(@PathVariable long id) {
        Stadium stadium = stadiumService.getById(id);
        if (stadium == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(stadium);
    }

    @PostMapping
    public ResponseEntity<Stadium> add(@RequestBody Stadium stadium) {
        return ResponseEntity.ok(stadiumService.add(stadium));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Stadium> update(@PathVariable long id, @RequestBody Stadium stadium) {
        Stadium updated = stadiumService.update(id, stadium);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = stadiumService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
