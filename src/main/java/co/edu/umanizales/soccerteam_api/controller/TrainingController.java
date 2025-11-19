package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Training;
import co.edu.umanizales.soccerteam_api.service.TrainingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainings")
public class TrainingController {

    private final TrainingService trainingService;

    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @GetMapping
    public List<Training> getAll() {
        return trainingService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Training> getById(@PathVariable Long id) {
        Training training = trainingService.getById(id);
        if (training == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(training);
    }

    @PostMapping
    public ResponseEntity<Training> add(@RequestBody Training training) {
        return ResponseEntity.ok(trainingService.add(training));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Training> update(@PathVariable Long id, @RequestBody Training training) {
        Training updated = trainingService.update(id, training);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = trainingService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
