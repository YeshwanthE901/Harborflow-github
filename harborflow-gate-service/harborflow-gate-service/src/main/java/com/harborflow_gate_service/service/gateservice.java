package com.harborflow_gate_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.harborflow_gate_service.client.containerclient;
import com.harborflow_gate_service.entity.gate;
import com.harborflow_gate_service.repository.gaterepository;

@Service
public class gateservice {

    private final gaterepository repository;
    private final containerclient containerClient;

    public gateservice(
            gaterepository repository,
            containerclient containerClient) {

        this.repository = repository;
        this.containerClient = containerClient;
    }

    // Create gate record
    public gate create(gate gate) {
        return repository.save(gate);
    }

    // Get all gate records
    public List<gate> getAll() {
        return repository.findAll();
    }

    // Get gate by ID
    public Optional<gate> getById(Long id) {
        return repository.findById(id);
    }

    // Update gate record
    public gate update(Long id, gate newGate) {

        Optional<gate> result = repository.findById(id);

        if (result.isEmpty()) {
            return null;
        }

        gate existing = result.get();

        existing.setContainerNumber(newGate.getContainerNumber());
        existing.setTruckNumber(newGate.getTruckNumber());
        existing.setDriverName(newGate.getDriverName());
        existing.setDriverPhone(newGate.getDriverPhone());
        existing.setGateType(newGate.getGateType());
        existing.setStatus(newGate.getStatus());

        return repository.save(existing);
    }

    // Delete gate record
    public boolean delete(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    // Container check-in workflow
    public gate checkIn(gate gate) {

        // Set gate information
        gate.setGateType("ENTRY");
        gate.setStatus("CHECKED_IN");

        // Save gate record
        gate savedGate = repository.save(gate);

        // Update container status
        containerClient.updateContainerStatus(
                gate.getContainerNumber(),
                "IN_YARD"
        );

        return savedGate;
    }

    // Container check-out workflow
    public gate checkOut(Long id) {

        Optional<gate> result = repository.findById(id);

        if (result.isEmpty()) {
            return null;
        }

        gate existing = result.get();

        // Set gate information
        existing.setGateType("EXIT");
        existing.setStatus("CHECKED_OUT");

        // Save gate record
        gate savedGate = repository.save(existing);

        // Update container status
        containerClient.updateContainerStatus(
                existing.getContainerNumber(),
                "AVAILABLE"
        );

        return savedGate;
    }
}