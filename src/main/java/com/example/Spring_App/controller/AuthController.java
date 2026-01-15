package com.example.Spring_App.controller;

import com.example.Spring_App.model.Users;
import com.example.Spring_App.security.JwtTokenManager;
import com.example.Spring_App.service.UsersService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsersService usersService;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthController(
            UsersService usersService,
            BCryptPasswordEncoder passwordEncoder
    ) {
        this.usersService = usersService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String rawPassword = request.get("password");
        String nom = request.get("nom");
        String prenom = request.get("prenom");

        // Vérifier si l'utilisateur existe déjà
        Users existingUser = usersService.findByEmailIgnoreCase(email);
        if (existingUser != null) {
            throw new RuntimeException("Un utilisateur avec cet email existe déjà");
        }

        // Valider les champs obligatoires
        if (email == null || email.isEmpty() || rawPassword == null || rawPassword.isEmpty()) {
            throw new RuntimeException("Email et mot de passe sont obligatoires");
        }

        // Hash du mot de passe
        String encodedPassword = passwordEncoder.encode(rawPassword);

        // Créer le nouvel utilisateur
        Users newUser = new Users();
        newUser.setEmail(email);
        newUser.setPassword(encodedPassword);
        newUser.setNom(nom);
        newUser.setPrenom(prenom);
        newUser.setActive(true); // Activer le compte par défaut

        // Sauvegarder l'utilisateur
        usersService.save(newUser);

        // Générer le token
        String token = JwtTokenManager.generateToken(String.valueOf(newUser.getId()));

        return Map.of(
                "token", token,
                "message", "Inscription réussie",
                "userId", String.valueOf(newUser.getId())
        );
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String rawPassword = request.get("password");

        Users user = usersService.findByEmailIgnoreCase(email);
        if (user != null && passwordEncoder.matches(rawPassword, user.getPassword())) {
            String token = JwtTokenManager.generateToken(String.valueOf(user.getId()));
            return Map.of("token", token);
        } else {
            throw new RuntimeException("Invalid email or password");
        }
    }
}

