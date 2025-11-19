package co.edu.umanizales.soccerteam_api.service;

import co.edu.umanizales.soccerteam_api.model.Contract;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContractService {
    private final List<Contract> contracts = new ArrayList<>();
    private long nextId = 1L;

    public List<Contract> getAll() {
        return contracts;
    }

    public Contract getById(long id) {
        for (Contract c : contracts) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Contract add(Contract contract) {
        contract.setId(nextId++);
        contracts.add(contract);
        return contract;
    }

    public Contract update(long id, Contract updated) {
        for (int i = 0; i < contracts.size(); i++) {
            Contract current = contracts.get(i);
            if (current.getId() == id) {
                updated.setId(id);
                contracts.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(long id) {
        for (int i = 0; i < contracts.size(); i++) {
            if (contracts.get(i).getId() == id) {
                contracts.remove(i);
                return true;
            }
        }
        return false;
    }
}
