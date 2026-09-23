package com.harborflow_container_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harborflow_container_service.entity.container;

public interface containerrepository extends JpaRepository<container, Long> {

    Optional<container> findByContainerNumber(String containerNumber);
}