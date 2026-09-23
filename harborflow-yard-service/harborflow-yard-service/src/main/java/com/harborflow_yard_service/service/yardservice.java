package com.harborflow_yard_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.harborflow_yard_service.entity.yard;
import com.harborflow_yard_service.repository.yardrepository;

@Service
public class yardservice {

    private final yardrepository repository;

    public yardservice(yardrepository repository) {
        this.repository = repository;
    }

    public yard create(yard yard) {
        return repository.save(yard);
    }

    public List<yard> getAll() {
        return repository.findAll();
    }

    public Optional<yard> getById(Long id) {
        return repository.findById(id);
    }

    public yard update(Long id, yard newYard) {
        Optional<yard> result = repository.findById(id);

        if (result.isEmpty()) {
            return null;
        }

        yard existing = result.get();

        existing.setYardName(newYard.getYardName());
        existing.setLocation(newYard.getLocation());
        existing.setTotalSlots(newYard.getTotalSlots());
        existing.setAvailableSlots(newYard.getAvailableSlots());

        return repository.save(existing);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    // Place a container in the yard
    public yard placeContainer(Long id) {

        Optional<yard> result = repository.findById(id);

        if (result.isEmpty()) {
            return null;
        }

        yard existing = result.get();

        if (existing.getAvailableSlots() == null ||
            existing.getAvailableSlots() <= 0) {

            return null;
        }

        existing.setAvailableSlots(
                existing.getAvailableSlots() - 1
        );

        return repository.save(existing);
    }
}