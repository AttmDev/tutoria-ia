package br.edu.tutoria.worker.messaging;

public record RespostaMessage(String correlationId, String userId, String texto, boolean erro) {}