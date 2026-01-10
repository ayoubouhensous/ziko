package com.example.gateway.controller;

import jakarta.ws.rs.core.Response;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.gateway.dto.SignupRequest;

@RestController
@RequestMapping("/api")
public class SignupController {

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        try {
            // Crée client admin Keycloak
            Keycloak keycloakAdmin = KeycloakBuilder.builder()
                    .serverUrl("http://localhost:8080")
                    .realm("master")
                    .username("admin") // admin Keycloak
                    .password("admin")
                    .clientId("admin-cli")
                    .build();

            UserRepresentation user = new UserRepresentation();
            user.setUsername(request.getUsername());
            user.setEmail(request.getEmail());
            user.setEnabled(true);

            Response response = keycloakAdmin.realm("myrealm").users().create(user);
            if (response.getStatus() != 201) {
                return ResponseEntity.status(response.getStatus()).body("Erreur création utilisateur");
            }

            // Définir le mot de passe
            String userId = CreatedResponseUtil.getCreatedId(response);
            CredentialRepresentation cred = new CredentialRepresentation();
            cred.setTemporary(false);
            cred.setType(CredentialRepresentation.PASSWORD);
            cred.setValue(request.getPassword());
            keycloakAdmin.realm("myrealm").users().get(userId).resetPassword(cred);

            return ResponseEntity.ok("Utilisateur créé !");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur serveur: " + e.getMessage());
        }
    }
}
