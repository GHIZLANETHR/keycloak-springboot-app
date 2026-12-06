
package org.ghizlane.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @Operation(
            summary = "API publique",
            description = "Accessible sans authentification"
    )
    @GetMapping("/public")
    public Map<String, String> publicEndpoint() {

        return Map.of(
                "message",
                "Bienvenue dans l'API publique !"
        );
    }

    @Operation(
            summary = "Profil utilisateur",
            description = "Accessible aux rôles USER et ADMIN",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @GetMapping("/user/profile")
    public Map<String, Object> userProfile(
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();

        return Map.of(
                "message", "Authentification réussie",
                "username", jwt.getClaimAsString("preferred_username"),
                "email", jwt.getClaimAsString("email"),
                "subject", jwt.getSubject()
        );
    }

    @Operation(
            summary = "Dashboard administrateur",
            description = "Accessible uniquement au rôle ADMIN",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @GetMapping("/admin/dashboard")
    public Map<String, String> adminDashboard() {

        return Map.of(
                "message",
                "Bienvenue dans l'espace administrateur !"
        );
    }

    @Operation(
            summary = "API sécurisée",
            description = "Accessible à tout utilisateur authentifié",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @GetMapping("/secure")
    public Map<String, String> secureEndpoint() {

        return Map.of(
                "message",
                "Vous avez accès à cette ressource sécurisée."
        );
    }
}
