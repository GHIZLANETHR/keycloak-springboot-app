
package org.ghizlane.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    // Accessible sans authentification
    @GetMapping("/public")
    public Map<String, String> publicEndpoint() {

        return Map.of(
                "message",
                "Bienvenue dans l'API publique !"
        );
    }

    // Accessible aux utilisateurs USER et ADMIN
    @GetMapping("/user/profile")
    public Map<String, Object> userProfile(
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();

        return Map.of(
                "message", "Authentification réussie",
                "username", jwt.getClaimAsString(
                        "preferred_username"
                ),
                "email", jwt.getClaimAsString("email"),
                "subject", jwt.getSubject()
        );
    }

    // Accessible uniquement aux ADMIN
    @GetMapping("/admin/dashboard")
    public Map<String, String> adminDashboard() {

        return Map.of(
                "message",
                "Bienvenue dans l'espace administrateur !"
        );
    }

    // Accessible aux utilisateurs authentifiés
    @GetMapping("/secure")
    public Map<String, String> secureEndpoint() {

        return Map.of(
                "message",
                "Vous avez accès à cette ressource sécurisée."
        );
    }
}
