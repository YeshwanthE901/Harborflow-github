package com.harborflow_gate_service.controller;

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

import com.harborflow_gate_service.entity.gate;
import com.harborflow_gate_service.service.gateservice;

@RestController
@RequestMapping("/gates")
public class gatecontroller {

    private final gateservice service;

    public gatecontroller(gateservice service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<gate> create(@RequestBody gate gate) {
        return ResponseEntity.ok(service.create(gate));
    }

    @GetMapping
    public ResponseEntity<List<gate>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<gate> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<gate> update(
            @PathVariable Long id,
            @RequestBody gate gate) {

        gate updated = service.update(id, gate);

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

    // Check-in a container at the gate
    @PostMapping("/check-in")
    public ResponseEntity<gate> checkIn(@RequestBody gate gate) {
        return ResponseEntity.ok(service.checkIn(gate));
    }

    // Check-out a container from the gate
    @PostMapping("/check-out/{id}")
    public ResponseEntity<gate> checkOut(@PathVariable Long id) {

        gate result = service.checkOut(id);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }
}