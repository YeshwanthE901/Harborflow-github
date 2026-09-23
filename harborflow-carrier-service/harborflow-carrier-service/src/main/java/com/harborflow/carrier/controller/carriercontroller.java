package com.harborflow.carrier.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.harborflow.carrier.entity.carrier;
import com.harborflow.carrier.service.carrierservice;

@RestController
@RequestMapping("/carriers")
public class carriercontroller {

    private final carrierservice service;

    public carriercontroller(carrierservice service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<carrier> create(@RequestBody carrier carrier) {
        return ResponseEntity.ok(service.create(carrier));
    }

    @GetMapping
    public ResponseEntity<List<carrier>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<carrier> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<carrier> update(
            @PathVariable Long id,
            @RequestBody carrier carrier) {

        carrier updated = service.update(id, carrier);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!service.delete(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}