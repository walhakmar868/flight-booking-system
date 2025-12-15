package com.iit.flightbooking.controllers;

import com.iit.flightbooking.entities.Traveler;
import com.iit.flightbooking.services.TravelerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travelers") // fixed base URL
@RequiredArgsConstructor
public class TravelerController {

    private final TravelerService travelerService;

    // CREATE a new traveler
    @PostMapping
    public ResponseEntity<Traveler> create(@Valid @RequestBody Traveler traveler) {
        Traveler savedTraveler = travelerService.create(traveler);
        return new ResponseEntity<>(savedTraveler, HttpStatus.CREATED);
    }

    // GET all travelers
    @GetMapping
    public ResponseEntity<List<Traveler>> getAll() {
        return ResponseEntity.ok(travelerService.findAll());
    }

    // GET a traveler by ID
    @GetMapping("/{id}")
    public ResponseEntity<Traveler> getById(@PathVariable String id) {
        return ResponseEntity.ok(travelerService.findById(id));
    }

    // UPDATE a traveler by ID
    @PutMapping("/{id}")
    public ResponseEntity<Traveler> update(@PathVariable String id, @Valid @RequestBody Traveler traveler) {
        return ResponseEntity.ok(travelerService.update(id, traveler));
    }

    // DELETE a traveler by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        travelerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
