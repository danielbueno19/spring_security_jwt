package com.security_jwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class ProfileController {

    @PostMapping("/documentacion")
    public ResponseEntity<String> obtenerDocumentacion(){
        return ResponseEntity.ok("Acceso concedido a documetos privados por privilegios");
    }
}
