package com.example.gateway.service;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Component
public class SseEmitterRegistry {

    private static final Logger log = LoggerFactory.getLogger(SseEmitterRegistry.class);
    private static final long TIMEOUT_MS = 30 * 60 * 1000L;

    private final Map<String, SseEmitter> emitters = new ConcurrentHashMap<>();

    public SseEmitter registrar(String userId) {
        SseEmitter emitter = new SseEmitter(TIMEOUT_MS);

        SseEmitter antigo = emitters.put(userId, emitter);
        if (antigo != null) {
            antigo.complete();
        }

        emitter.onCompletion(() -> emitters.remove(userId, emitter));
        emitter.onTimeout(() -> emitters.remove(userId, emitter));
        emitter.onError(e -> emitters.remove(userId, emitter));

        try {
            emitter.send(SseEmitter.event().name("conectado").data("ok"));
        } catch (IOException e) {
            emitters.remove(userId, emitter);
        }
        return emitter;
    }

    public boolean enviar(String userId, String evento, Object dados) {
        SseEmitter emitter = emitters.get(userId);
        if (emitter == null) {
            log.warn("Nenhum emitter ativo para o usuário {}", userId);
            return false;
        }
        try {
            emitter.send(SseEmitter.event().name(evento).data(dados));
            return true;
        } catch (IOException | IllegalStateException e) {
            log.warn("Falha ao enviar SSE para {}: {}", userId, e.getMessage());
            emitters.remove(userId, emitter);
            return false;
        }
    }
}