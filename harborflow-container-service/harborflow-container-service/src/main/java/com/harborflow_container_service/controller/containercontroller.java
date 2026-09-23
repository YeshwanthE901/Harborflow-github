package com.harborflow_container_service.controller;

import com.harborflow_container_service.entity.container;
import com.harborflow_container_service.service.containerservice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/containers")
public class containercontroller {

    private final containerservice service;

    public containercontroller(containerservice service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<container> create(
            @RequestBody container container) {

        return ResponseEntity.ok(service.create(container));
    }

    @GetMapping
    public ResponseEntity<List<container>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<container> getById(
            @PathVariable Long id) {

        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<container> update(
            @PathVariable Long id,
            @RequestBody container container) {

        container updated = service.update(id, container);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        if (!service.delete(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/status/{containerNumber}")
    public ResponseEntity<container> updateStatus(
            @PathVariable String containerNumber,
            @RequestParam String status) {

        container updated =
                service.updateStatusByContainerNumber(
                        containerNumber, status);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }
}