package co.edu.umanizales.soccerteam_api.controller;

import co.edu.umanizales.soccerteam_api.model.Contract;
import co.edu.umanizales.soccerteam_api.service.ContractService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contracts")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    @GetMapping
    public List<Contract> getAll() {
        return contractService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contract> getById(@PathVariable long id) {
        Contract contract = contractService.getById(id);
        if (contract == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(contract);
    }

    @PostMapping
    public ResponseEntity<Contract> add(@RequestBody Contract contract) {
        return ResponseEntity.ok(contractService.add(contract));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contract> update(@PathVariable long id, @RequestBody Contract contract) {
        Contract updated = contractService.update(id, contract);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = contractService.delete(id);
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
