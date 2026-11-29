package br.edu.tutoria.worker.messaging;

public record PerguntaMessage(String correlationId, String userId, String texto) {}