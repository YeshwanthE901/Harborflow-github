package com.harborflow_yard_service.repository;

import com.harborflow_yard_service.entity.yard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface yardrepository extends JpaRepository<yard, Long> {
}