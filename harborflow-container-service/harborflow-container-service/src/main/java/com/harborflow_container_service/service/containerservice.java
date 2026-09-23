package com.harborflow_container_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.harborflow_container_service.entity.container;
import com.harborflow_container_service.repository.containerrepository;

@Service
public class containerservice {

    private final containerrepository repository;

    public containerservice(containerrepository repository) {
        this.repository = repository;
    }

    public container create(container container) {
        return repository.save(container);
    }

    public List<container> getAll() {
        return repository.findAll();
    }

    public Optional<container> getById(Long id) {
        return repository.findById(id);
    }

    public container update(Long id, container newContainer) {
        Optional<container> result = repository.findById(id);

        if (result.isEmpty()) {
            return null;
        }

        container existing = result.get();

        existing.setContainerNumber(newContainer.getContainerNumber());
        existing.setType(newContainer.getType());
        existing.setSize(newContainer.getSize());
        existing.setStatus(newContainer.getStatus());
        existing.setCarrierId(newContainer.getCarrierId());

        return repository.save(existing);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    public container updateStatusByContainerNumber(
            String containerNumber,
            String status) {

        Optional<container> result =
                repository.findByContainerNumber(containerNumber);

        if (result.isEmpty()) {
            return null;
        }

        container existing = result.get();
        existing.setStatus(status);

        return repository.save(existing);
    }
}