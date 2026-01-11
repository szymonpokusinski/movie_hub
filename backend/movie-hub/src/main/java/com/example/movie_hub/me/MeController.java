package com.example.movie_hub.me;

import com.example.movie_hub.security.user.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/me")
public class MeController {

    private final UserRepository repository;

    public MeController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String me(Authentication authentication) {
        String email = authentication.getName();

        var user = repository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        return user.getEmail();
    }
}
