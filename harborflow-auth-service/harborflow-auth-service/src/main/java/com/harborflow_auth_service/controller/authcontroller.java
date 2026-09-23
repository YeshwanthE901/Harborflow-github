package com.harborflow_auth_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.harborflow_auth_service.dto.loginrequest;
import com.harborflow_auth_service.dto.loginresponse;
import com.harborflow_auth_service.entity.user;
import com.harborflow_auth_service.service.authservice;

@RestController
@RequestMapping("/auth")
public class authcontroller {

    private final authservice service;

    public authcontroller(authservice service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<user> register(@RequestBody user user) {
        return ResponseEntity.ok(service.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<loginresponse> login(
            @RequestBody loginrequest request) {

        String token = service.login(
                request.getUsername(),
                request.getPassword()
        );

        if (token == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(
                new loginresponse(token)
        );
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("JWT authentication successful");
    }
}