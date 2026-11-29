package com.example.gateway.controller;

import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.example.gateway.service.SseEmitterRegistry;

@RestController
@RequestMapping("/api")
public class StreamController {

    private final SseEmitterRegistry registry;

    public StreamController(SseEmitterRegistry registry) {
        this.registry = registry;
    }

    @GetMapping(path = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter stream(@AuthenticationPrincipal Jwt jwt) {
        return registry.registrar(jwt.getSubject());
    }
}