package com.harborflow.carrier.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harborflow.carrier.entity.carrier;

public interface carrierrepository extends JpaRepository<carrier, Long> {
}