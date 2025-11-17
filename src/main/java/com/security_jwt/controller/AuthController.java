package com.security_jwt.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(){
        return "Login exitoso";
    }

    @PostMapping("/register")
    public String registarUsuario(){
        return "Registro exitoso";
    }
}
