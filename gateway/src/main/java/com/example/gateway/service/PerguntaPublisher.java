package com.example.gateway.service;

import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.example.gateway.config.RabbitConfig;
import com.example.gateway.messaging.PerguntaMessage;

@Service
public class PerguntaPublisher {

    private final RabbitTemplate rabbitTemplate;

    public PerguntaPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public String publicar(String userId, String texto) {
        String correlationId = UUID.randomUUID().toString();
        PerguntaMessage msg = new PerguntaMessage(correlationId, userId, texto);
        rabbitTemplate.convertAndSend(RabbitConfig.PERGUNTAS_QUEUE, msg);
        return correlationId;
    }
}