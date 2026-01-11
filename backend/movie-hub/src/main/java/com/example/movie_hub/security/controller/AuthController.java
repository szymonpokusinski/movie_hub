package com.example.movie_hub.security.controller;

import com.example.movie_hub.security.dto.AuthResponse;
import com.example.movie_hub.security.dto.LoginRequest;
import com.example.movie_hub.security.dto.RegisterRequest;
import com.example.movie_hub.security.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController{

    private final AuthService service;

    public AuthController(AuthService service){
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request){
        service.register(request);
        return  ResponseEntity.status(200).build();
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return service.login(request);
    }
}
