package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.JwtResponse;
import com.example.taskmanagement.dto.LoginRequest;
import com.example.taskmanagement.dto.SignupRequest;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController 
{
    @Autowired
    AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) 
    {
        JwtResponse jwtResponse = authService.authenticateUser(loginRequest);
        return ResponseEntity.ok(jwtResponse);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody SignupRequest signUpRequest) 
    {
        User user = authService.registerUser(signUpRequest);
        return ResponseEntity.ok("User registered successfully!");
    }
}