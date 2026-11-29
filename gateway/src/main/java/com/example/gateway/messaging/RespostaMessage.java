package com.example.gateway.messaging;

public record RespostaMessage(String correlationId, String userId, String texto, boolean erro) {}