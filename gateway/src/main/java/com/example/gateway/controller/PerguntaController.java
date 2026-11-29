package com.example.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gateway.dto.PerguntaRequest;
import com.example.gateway.dto.PerguntaResponse;
import com.example.gateway.service.PerguntaPublisher;

@RestController
@RequestMapping("/api/perguntas")
public class PerguntaController {

    private final PerguntaPublisher publisher;

    public PerguntaController(PerguntaPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    public ResponseEntity<PerguntaResponse> enviar(@RequestBody PerguntaRequest request,
                                                @AuthenticationPrincipal Jwt jwt) {
        if (request.texto() == null || request.texto().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        String userId = jwt.getSubject();
        String correlationId = publisher.publicar(userId, request.texto());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(new PerguntaResponse(correlationId));
    }
}