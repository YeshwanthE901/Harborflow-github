package com.harborflow_auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harborflow_auth_service.entity.user;

public interface userrepository extends JpaRepository<user, Long> {

    Optional<user> findByUsername(String username);

    Optional<user> findByEmail(String email);
}