package com.harborflow_yard_service.controller;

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

import com.harborflow_yard_service.entity.yard;
import com.harborflow_yard_service.service.yardservice;

@RestController
@RequestMapping("/yards")
public class yardcontroller {

    private final yardservice service;

    public yardcontroller(yardservice service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<yard> create(@RequestBody yard yard) {
        return ResponseEntity.ok(service.create(yard));
    }

    @GetMapping
    public ResponseEntity<List<yard>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<yard> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<yard> update(
            @PathVariable Long id,
            @RequestBody yard yard) {

        yard updated = service.update(id, yard);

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

    // Place a container in the yard
    @PostMapping("/{id}/place")
    public ResponseEntity<yard> placeContainer(
            @PathVariable Long id) {

        yard updated = service.placeContainer(id);

        if (updated == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(updated);
    }
}