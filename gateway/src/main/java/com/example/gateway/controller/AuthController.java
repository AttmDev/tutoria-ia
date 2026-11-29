package com.example.gateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gateway.dto.LoginRequest;
import com.example.gateway.dto.LoginResponse;
import com.example.gateway.security.JwtService;
import com.example.gateway.security.UsuarioStore;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioStore usuarios;
    private final JwtService jwtService;

    public AuthController(UsuarioStore usuarios, JwtService jwtService) {
        this.usuarios = usuarios;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        if (req.usuario() == null || req.senha() == null
                || !usuarios.autenticar(req.usuario(), req.senha())) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(new LoginResponse(jwtService.gerar(req.usuario()), req.usuario()));
    }
}