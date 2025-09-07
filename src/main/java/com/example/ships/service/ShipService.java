package com.example.ships.service;

import com.example.ships.model.Ship;
import com.example.ships.repo.ShipRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class ShipService {
    private final ShipRepository repository;

    public ShipService(ShipRepository repository) {
        this.repository = repository;
        repository.save(new Ship(null, "Aurora", "captain.aurora@example.com", OffsetDateTime.now()));
        repository.save(new Ship(null, "Poseidon", null, OffsetDateTime.now().minusDays(1)));
    }

    public List<Ship> getAll() { return repository.findAll(); }

    public Ship getById(long id) {
        return repository.findById(id).orElseThrow(() -> new java.util.NoSuchElementException("Ship not found: " + id));
    }

    public Ship create(String name, String email) {
        Ship ship = new Ship(null, name, email, OffsetDateTime.now());
        return repository.save(ship);
    }

    public Ship update(long id, String name, String email) {
        Ship existing = getById(id);
        existing.setName(name);
        existing.setEmail(email);
        return repository.save(existing);
    }

    public void delete(long id) {
        boolean removed = repository.deleteById(id);
        if (!removed) throw new java.util.NoSuchElementException("Ship not found: " + id);
    }
}
