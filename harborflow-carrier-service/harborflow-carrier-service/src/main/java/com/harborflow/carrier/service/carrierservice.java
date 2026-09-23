package com.harborflow.carrier.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.harborflow.carrier.entity.carrier;
import com.harborflow.carrier.repository.carrierrepository;

@Service
public class carrierservice {

    private final carrierrepository repository;

    public carrierservice(carrierrepository repository) {
        this.repository = repository;
    }

    public carrier create(carrier carrier) {
        return repository.save(carrier);
    }

    public List<carrier> getAll() {
        return repository.findAll();
    }

    public Optional<carrier> getById(Long id) {
        return repository.findById(id);
    }

    public carrier update(Long id, carrier newCarrier) {

        Optional<carrier> result = repository.findById(id);

        if (result.isEmpty()) {
            return null;
        }

        carrier existing = result.get();

        existing.setName(newCarrier.getName());
        existing.setCode(newCarrier.getCode());
        existing.setCountry(newCarrier.getCountry());
        existing.setContactEmail(newCarrier.getContactEmail());
        existing.setPhone(newCarrier.getPhone());

        return repository.save(existing);
    }

    public boolean delete(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}