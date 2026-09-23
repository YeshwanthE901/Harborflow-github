package com.harborflow_auth_service.service;

import com.harborflow_auth_service.entity.user;
import com.harborflow_auth_service.repository.userrepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class authservice {

    private final userrepository repository;
    private final PasswordEncoder passwordEncoder;
    private final jwtservice jwtService;

    public authservice(userrepository repository,
                       PasswordEncoder passwordEncoder,
                       jwtservice jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public user register(user newUser) {

        newUser.setPassword(
                passwordEncoder.encode(newUser.getPassword())
        );

        return repository.save(newUser);
    }

    public String login(String username, String password) {

        Optional<user> result = repository.findByUsername(username);

        if (result.isEmpty()) {
            return null;
        }

        user existingUser = result.get();

        if (!passwordEncoder.matches(
                password,
                existingUser.getPassword())) {
            return null;
        }

        return jwtService.generateToken(username);
    }
}