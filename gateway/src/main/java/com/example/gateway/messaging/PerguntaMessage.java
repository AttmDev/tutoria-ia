package com.example.gateway.messaging;

public record PerguntaMessage(String correlationId, String userId, String texto) {}