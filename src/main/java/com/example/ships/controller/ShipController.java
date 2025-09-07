package com.example.ships.controller;

import com.example.ships.dto.CreateShipRequest;
import com.example.ships.dto.UpdateShipRequest;
import com.example.ships.model.Ship;
import com.example.ships.service.ShipService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/ships")
public class ShipController {

    private final ShipService service;

    public ShipController(ShipService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ship> getAll() {
        return service.getAll();
    }

    @PostMapping
    public ResponseEntity<Ship> create(@Valid @RequestBody CreateShipRequest req) {
        Ship created = service.create(req.getName(), req.getEmail());
        return ResponseEntity.created(URI.create("/ships/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public Ship getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Ship update(@PathVariable long id, @Valid @RequestBody UpdateShipRequest req) {
        return service.update(id, req.getName(), req.getEmail());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
