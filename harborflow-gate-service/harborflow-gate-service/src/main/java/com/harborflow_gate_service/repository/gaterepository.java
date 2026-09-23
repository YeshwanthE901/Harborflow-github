package com.harborflow_gate_service.repository;

import com.harborflow_gate_service.entity.gate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface gaterepository extends JpaRepository<gate, Long> {
}