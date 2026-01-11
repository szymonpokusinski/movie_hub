package com.example.movie_hub.security.service;

import com.example.movie_hub.security.dto.AuthResponse;
import com.example.movie_hub.security.dto.LoginRequest;
import com.example.movie_hub.security.dto.RegisterRequest;
import com.example.movie_hub.security.user.AppUser;
import com.example.movie_hub.security.user.Role;
import com.example.movie_hub.security.user.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthService(
            UserRepository repository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authManager,
            JwtService jwtService
    ){
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request){
        if(repository.existsByEmail(request.email())){
           throw new IllegalArgumentException("Email already taken");
        }

        AppUser user = new AppUser();
        user.setEmail(request.email());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);
        repository.save(user);
    }

    public AuthResponse login(LoginRequest request){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        return new AuthResponse(jwtService.generateToken(request.email()));
    }
}
