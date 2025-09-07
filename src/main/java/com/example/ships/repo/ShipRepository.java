package com.example.ships.repo;

import com.example.ships.model.Ship;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ShipRepository {
    private final Map<Long, Ship> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public List<Ship> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Ship> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Ship save(Ship ship) {
        if (ship.getId() == null) {
            ship.setId(idSeq.getAndIncrement());
        }
        store.put(ship.getId(), ship);
        return ship;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    public void clear() { store.clear(); idSeq.set(1); }
}
